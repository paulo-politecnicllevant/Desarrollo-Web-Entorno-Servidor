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
 *   docker compose exec tomcat java /apps/repas5-excursions/proves/Prova.java
 * Ha de dir [OK] a totes les línies. Es pot executar tantes vegades com vulgueu.
 */
public class Prova {

    static final String BASE = "http://localhost:8080/excursions";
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
                System.out.println("L'aplicació /excursions no està desplegada. És dins la carpeta base? Està en marxa docker compose up?");
                return;
            }
            proves(args.length > 0 ? args[0].toUpperCase() : "");
        } catch (ConnectException e) {
            System.out.println("No es pot connectar amb Tomcat. Està en marxa docker compose up?");
            return;
        }
        System.out.println();
        System.out.println("Repàs 5" + (args.length > 0 ? ", part " + args[0].toUpperCase() : "") + ": " + bones + " de " + total);
    }

    static void proves(String part) throws Exception {
        Navegador a = new Navegador();

        System.out.println("── R1. La llista");
        HttpResponse<String> r = a.get("/excursions");
        String h = r.body();
        comprova("GET /excursions dona 200", r.statusCode() == 200);
        comprova("Ordenades per dia: Massanella, Talaia Moreia, Santueri, Pareis",
                h.indexOf("Massanella") >= 0 && h.indexOf("Massanella") < h.indexOf("Talaia Moreia")
                        && h.indexOf("Talaia Moreia") < h.indexOf("Santueri") && h.indexOf("Santueri") < h.indexOf("Pareis"));
        comprova("El dia surt com a 16/01/2027", h.contains("16/01/2027"));
        comprova("El nom passa per c:out: Sa Trapa &amp; Cala d&#039;Egos", h.contains("Sa Trapa &amp; Cala d&#039;Egos"));
        comprova("Massanella surt com a «Completa»", fila(h, "Massanella").contains("Completa"));
        comprova("Talaia Moreia té «11 lliures»", fila(h, "Talaia Moreia").contains("11 lliures"));
        comprova("Sense entrar no hi ha cap botó «Apuntar-me»", r.statusCode() == 200 && !h.contains("Apuntar-me"));

        System.out.println("── R3. El filtre de /socis/*");
        comprova("Sense entrar, /socis/nova redirigeix a /login", redirigeix(a.get("/socis/nova"), "/excursions/login"));
        comprova("Sense entrar, apuntar-se redirigeix a /login", redirigeix(a.post("/socis/apunta", "id", "2"), "/excursions/login"));

        System.out.println("── R2. Entrar");
        r = a.post("/login", "nom", "joana", "contrasenya", "dolenta");
        comprova("Una contrasenya dolenta dona 401, i el nom hi continua", r.statusCode() == 401 && r.body().contains("value=\"joana\""));
        String abans = a.sessio();
        r = a.post("/login", "nom", "joana", "contrasenya", "joana123");
        comprova("Una contrasenya bona dona 302 a /excursions", redirigeix(r, "/excursions/excursions"));
        comprova("L'id de la sessió canvia en entrar", !abans.isEmpty() && !a.sessio().isEmpty() && !abans.equals(a.sessio()));
        h = a.get("/excursions").body();
        comprova("Ara la llista diu «joana» i té botons «Apuntar-me»", h.contains("joana") && h.contains("Apuntar-me"));
        comprova("Massanella, que és completa, no té botó", h.contains("Apuntar-me") && !fila(h, "Massanella").contains("Apuntar-me"));

        System.out.println("── R5. Nova excursió");
        comprova("GET /socis/nova dona 200", a.get("/socis/nova").statusCode() == 200);
        r = a.post("/socis/nova", "nom", "Prova", "zona", " ", "dia", LocalDate.now().plusDays(30).toString(), "places", "10");
        comprova("Sense zona dona 400, es veuen els errors, i el nom hi continua",
                r.statusCode() == 400 && r.body().contains("class=\"errors\"") && r.body().contains("value=\"Prova\""));
        comprova("Un dia passat dona 400", a.post("/socis/nova", "nom", "Prova", "zona", "Llevant",
                "dia", LocalDate.now().minusDays(1).toString(), "places", "10").statusCode() == 400);
        comprova("Unes places que no són un nombre donen 400, i no 500", a.post("/socis/nova", "nom", "Prova", "zona", "Llevant",
                "dia", LocalDate.now().plusDays(30).toString(), "places", "moltes").statusCode() == 400);
        comprova("0 places dona 400", a.post("/socis/nova", "nom", "Prova", "zona", "Llevant",
                "dia", LocalDate.now().plusDays(30).toString(), "places", "0").statusCode() == 400);
        String nom = "Excursió de prova " + System.currentTimeMillis();
        r = a.post("/socis/nova", "nom", nom, "zona", "Llevant", "dia", LocalDate.now().plusDays(400).toString(), "places", "1");
        comprova("Una excursió correcta dona 302 a /excursions", redirigeix(r, "/excursions/excursions"));
        h = a.get("/excursions").body();
        comprova("L'excursió nova surt a la llista, amb 1 lliure", fila(h, nom).contains("1 lliures"));

        System.out.println("── R4. Apuntar-se");
        String id = cerca(fila(h, nom), "name=\"id\" value=\"(\\d+)\"");
        comprova("Apuntar-se dona 302 a /excursions", !id.isEmpty() && redirigeix(a.post("/socis/apunta", "id", id), "/excursions/excursions"));
        comprova("Ara és completa", fila(a.get("/excursions").body(), nom).contains("Completa"));
        comprova("Apuntar-se a una excursió completa dona 409", a.post("/socis/apunta", "id", id).statusCode() == 409);
        r = a.post("/socis/apunta", "id", "999999");
        comprova("Una excursió que no existeix dona 409 o 404", !id.isEmpty() && (r.statusCode() == 409 || r.statusCode() == 404));
        comprova("Un id que no és un nombre dona 400", a.post("/socis/apunta", "id", "abc").statusCode() == 400);

        System.out.println("── R2. Sortir");
        comprova("Un GET a /logout dona 405", a.get("/logout").statusCode() == 405);
        comprova("Sortir dona 302 a /excursions", redirigeix(a.post("/logout"), "/excursions/excursions"));
        comprova("Després de sortir, /socis/nova torna a redirigir a /login", redirigeix(a.get("/socis/nova"), "/excursions/login"));
    }
}
