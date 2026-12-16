import java.net.ConnectException;
import java.net.CookieManager;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Comprova l'exercici contra l'aplicació en marxa. No cal copiar-lo enlloc ni compilar-lo. Des de la carpeta base:
 *   docker compose exec tomcat java /apps/repas4-biblioteca/proves/Prova.java A    (o B, per a la part de JPA)
 * Ha de dir [OK] a totes les línies. Es pot executar tantes vegades com vulgueu.
 */
public class Prova {

    static final String BASE = "http://localhost:8080/biblioteca";
    static int bones = 0, total = 0;

    /** Un navegador: guarda les galetes (la sessió), i no segueix els redirects perquè els puguem comprovar. */
    static class Navegador {
        final CookieManager galetes = new CookieManager();
        final HttpClient client = HttpClient.newBuilder().cookieHandler(galetes).build();

        HttpResponse<String> get(String ruta) throws Exception {
            return client.send(HttpRequest.newBuilder(URI.create(BASE + ruta)).build(), HttpResponse.BodyHandlers.ofString());
        }

        HttpResponse<String> post(String ruta, String... parells) throws Exception {
            StringBuilder cos = new StringBuilder();
            for (int i = 0; i < parells.length; i += 2) {
                cos.append(i == 0 ? "" : "&").append(parells[i]).append('=')
                        .append(URLEncoder.encode(parells[i + 1], StandardCharsets.UTF_8));
            }
            return client.send(HttpRequest.newBuilder(URI.create(BASE + ruta))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(cos.toString())).build(), HttpResponse.BodyHandlers.ofString());
        }

        String sessio() {
            return galetes.getCookieStore().getCookies().stream().filter(c -> c.getName().equals("JSESSIONID"))
                    .map(c -> c.getValue()).findFirst().orElse("");
        }
    }

    static void comprova(String que, boolean be) {
        total++;
        if (be) {
            bones++;
        }
        System.out.println((be ? "[OK]     " : "[ALERTA] ") + que);
    }

    /** On envia un redirect: la capçalera Location. */
    static String desti(HttpResponse<String> r) {
        return r.headers().firstValue("Location").orElse("");
    }

    static boolean redirigeix(HttpResponse<String> r, String ruta) {
        return r.statusCode() == 302 && desti(r).endsWith(ruta);
    }

    static int compta(String text, String que) {
        return text.split(Pattern.quote(que), -1).length - 1;
    }

    /** La fila de la taula (<tr>...</tr>) que conté el text, o "" si no n'hi ha cap. */
    static String fila(String html, String text) {
        for (String tros : html.split("<tr")) {
            if (tros.contains(text)) {
                return tros;
            }
        }
        return "";
    }

    /** El primer grup de l'expressió regular dins el text, o "" si no hi és. */
    static String cerca(String text, String regex) {
        Matcher m = Pattern.compile(regex).matcher(text);
        return m.find() ? m.group(1) : "";
    }

    public static void main(String[] args) throws Exception {
        try {
            if (new Navegador().get("/estils.css").statusCode() == 404) {
                System.out.println("L'aplicació /biblioteca no està desplegada. És dins la carpeta base? Està en marxa docker compose up?");
                return;
            }
            proves(args.length > 0 ? args[0].toUpperCase() : "");
        } catch (ConnectException e) {
            System.out.println("No es pot connectar amb Tomcat. Està en marxa docker compose up?");
            return;
        }
        System.out.println();
        System.out.println("Repàs 4" + (args.length > 0 ? ", part " + args[0].toUpperCase() : "") + ": " + bones + " de " + total);
    }

    static void proves(String part) throws Exception {
        if (!part.equals("A") && !part.equals("B")) {
            System.out.println("Digau quina part voleu comprovar: ... Prova.java A  (JDBC)  o  ... Prova.java B  (JPA)");
            System.exit(1);
        }
        Navegador n = new Navegador();
        String dao = part.equals("A") ? "LlibreDaoJdbcImpl" : "LlibreDaoJpaImpl";

        System.out.println("── getAll i cerca");
        HttpResponse<String> r = n.get("/llibres");
        String h = r.body();
        comprova("GET /llibres dona 200", r.statusCode() == 200);
        comprova("Les dades surten de " + dao + " (ho diu el peu de la llista)", h.contains("Dades: " + dao));
        if (!h.contains("Dades: " + dao)) {
            System.out.println("\nEncara no feis servir " + dao + ": canviau la línia del DAO a BibliotecaModel i compilau.");
            return;
        }
        comprova("Hi ha «Solitud», que només és a MySQL", h.contains("Solitud"));
        comprova("Ordenats per títol: Bearn, Llibre de les bèsties, Mirall trencat, Pa negre, Solitud",
                h.indexOf("Bearn") >= 0 && h.indexOf("Bearn") < h.indexOf("Llibre de les b") && h.indexOf("Llibre de les b") < h.indexOf("Mirall")
                        && h.indexOf("Mirall") < h.indexOf("Pa negre") && h.indexOf("Pa negre") < h.indexOf("Solitud"));
        h = n.get("/llibres?q=rodoreda").body();
        comprova("Cercar «rodoreda» troba Mirall trencat, i no Solitud", h.contains("Mirall trencat") && !h.contains("Solitud"));
        h = n.get("/llibres?q=" + URLEncoder.encode("Teixidor", StandardCharsets.UTF_8)).body();
        comprova("Cercar per autor, «Teixidor», troba Pa negre", h.contains("Pa negre") && !h.contains("Mirall"));
        r = n.get("/llibres?q=" + URLEncoder.encode("' OR 1=1 -- ", StandardCharsets.UTF_8));
        comprova("Cercar «' OR 1=1 -- » no troba res, i no dona cap error", r.statusCode() == 200 && r.body().contains("No s'ha trobat cap llibre"));

        System.out.println("── getById");
        String id = cerca(n.get("/llibres").body(), "llibre\\?id=(\\d+)\">Mirall trencat");
        r = n.get("/llibre?id=" + id);
        comprova("La fitxa de Mirall trencat dona 200 i diu Mercè Rodoreda", r.statusCode() == 200 && r.body().contains("Mercè Rodoreda"));
        comprova("Un id que no existeix dona 404", n.get("/llibre?id=999999").statusCode() == 404);

        System.out.println("── insert");
        String titol = "Llibre de prova " + System.currentTimeMillis();
        r = n.post("/nou", "titol", titol, "autor", "Anònim", "any", "2020");
        comprova("Un llibre nou dona 302 a /llibres", redirigeix(r, "/biblioteca/llibres"));
        h = n.get("/llibres").body();
        comprova("El llibre nou surt a la llista, a la biblioteca", fila(h, titol).contains("A la biblioteca"));
        String nou = cerca(fila(h, titol), "name=\"id\" value=\"(\\d+)\"");
        comprova("L'autor amb accent es guarda bé: Anònim", n.get("/llibre?id=" + nou).body().contains("Anònim"));

        System.out.println("── canviaPrestec");
        comprova("Prestar-lo dona 302 a /llibres", redirigeix(n.post("/prestec", "id", nou), "/biblioteca/llibres"));
        comprova("Ara surt prestat", fila(n.get("/llibres").body(), titol).contains("Prestat"));
        n.post("/prestec", "id", nou);
        comprova("Una altra vegada: torna a ser a la biblioteca", fila(n.get("/llibres").body(), titol).contains("A la biblioteca"));
        comprova("Un id que no existeix dona 404", n.post("/prestec", "id", "999999").statusCode() == 404);

        System.out.println("── delete");
        comprova("Esborrar-lo dona 302 a /llibres", redirigeix(n.post("/esborra", "id", nou), "/biblioteca/llibres"));
        comprova("Ja no surt a la llista", !nou.isEmpty() && !n.get("/llibres").body().contains(titol));
        comprova("Esborrar-lo una altra vegada dona 404", n.post("/esborra", "id", nou).statusCode() == 404);
    }
}
