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
 *   docker compose exec tomcat java /apps/repas2-padel/proves/Prova.java
 * Ha de dir [OK] a totes les línies. Es pot executar tantes vegades com vulgueu.
 */
public class Prova {

    static final String BASE = "http://localhost:8080/padel";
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
                System.out.println("L'aplicació /padel no està desplegada. És dins la carpeta base? Està en marxa docker compose up?");
                return;
            }
            proves(args.length > 0 ? args[0].toUpperCase() : "");
        } catch (ConnectException e) {
            System.out.println("No es pot connectar amb Tomcat. Està en marxa docker compose up?");
            return;
        }
        System.out.println();
        System.out.println("Repàs 2" + (args.length > 0 ? ", part " + args[0].toUpperCase() : "") + ": " + bones + " de " + total);
    }

    static void proves(String part) throws Exception {
        Navegador n = new Navegador();

        System.out.println("── GET /reserves");
        HttpResponse<String> r = n.get("/reserves");
        comprova("GET /reserves dona 200", r.statusCode() == 200);
        comprova("Surten les reserves de l'inici: Aina, Biel i Maria",
                r.body().contains("Aina") && r.body().contains("Biel") && r.body().contains("Maria"));

        System.out.println("── POST /reserves amb errors");
        r = n.post("/reserves", "nom", " ", "pista", "1", "hora", "12");
        comprova("Sense nom dona 400, i es veuen els errors", r.statusCode() == 400 && r.body().contains("class=\"errors\""));
        comprova("Amb errors també es veu la llista (Aina)", r.body().contains("Aina"));
        r = n.post("/reserves", "nom", "Pep", "pista", "3", "hora", "12");
        comprova("La pista 3 dona 400, i el nom Pep hi continua", r.statusCode() == 400 && r.body().contains("value=\"Pep\""));
        comprova("Les 8 dona 400", n.post("/reserves", "nom", "Pep", "pista", "1", "hora", "8").statusCode() == 400);
        comprova("Les 22 dona 400", n.post("/reserves", "nom", "Pep", "pista", "1", "hora", "22").statusCode() == 400);
        comprova("Una hora que no és un nombre dona 400, i no 500", n.post("/reserves", "nom", "Pep", "pista", "1", "hora", "abc").statusCode() == 400);
        comprova("La pista 1 a les 18 ja és d'Aina: 400", n.post("/reserves", "nom", "Pep", "pista", "1", "hora", "18").statusCode() == 400);

        System.out.println("── POST /reserves correcte");
        String nom = "Prova " + System.currentTimeMillis();
        r = null;
        for (int hora = 9; hora <= 21 && (r == null || r.statusCode() != 302); hora++) {
            r = n.post("/reserves", "nom", nom, "pista", "2", "hora", String.valueOf(hora));
        }
        comprova("Una reserva correcta dona 302 a /reserves (Post/Redirect/Get)", redirigeix(r, "/padel/reserves"));
        String h = n.get("/reserves").body();
        comprova("La reserva nova surt a la llista", h.contains(nom));

        System.out.println("── POST /anula");
        String id = cerca(fila(h, nom), "name=\"id\" value=\"(\\d+)\"");
        r = n.post("/anula", "id", id);
        comprova("Anul·lar dona 302 a /reserves", redirigeix(r, "/padel/reserves"));
        comprova("La reserva ja no hi és", !id.isEmpty() && !n.get("/reserves").body().contains(nom));
        comprova("Un id que no és un nombre dona 400", n.post("/anula", "id", "abc").statusCode() == 400);
        comprova("Un GET a /anula dona 405", n.get("/anula").statusCode() == 405);
    }
}
