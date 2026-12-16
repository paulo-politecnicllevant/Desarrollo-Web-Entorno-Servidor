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
 *   docker compose exec tomcat java /apps/repas1-platges/proves/Prova.java
 * Ha de dir [OK] a totes les línies. Es pot executar tantes vegades com vulgueu.
 */
public class Prova {

    static final String BASE = "http://localhost:8080/platges";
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
                System.out.println("L'aplicació /platges no està desplegada. És dins la carpeta base? Està en marxa docker compose up?");
                return;
            }
            proves(args.length > 0 ? args[0].toUpperCase() : "");
        } catch (ConnectException e) {
            System.out.println("No es pot connectar amb Tomcat. Està en marxa docker compose up?");
            return;
        }
        System.out.println();
        System.out.println("Repàs 1" + (args.length > 0 ? ", part " + args[0].toUpperCase() : "") + ": " + bones + " de " + total);
    }

    static void proves(String part) throws Exception {
        Navegador n = new Navegador();

        System.out.println("── Part 1: /estat");
        HttpResponse<String> r = n.get("/estat");
        comprova("GET /estat dona 200", r.statusCode() == 200);
        comprova("El Content-Type és text/plain", r.headers().firstValue("Content-Type").orElse("").startsWith("text/plain"));
        comprova("El text és «6 platges, 2 plenes»", r.body().strip().equals("6 platges, 2 plenes"));
        comprova("Un POST a /estat dona 405", n.post("/estat").statusCode() == 405);

        System.out.println("── Part 2: /platges i platges.jsp");
        r = n.get("/platges");
        String h = r.body();
        comprova("GET /platges dona 200", r.statusCode() == 200);
        comprova("Surten les sis platges", h.contains("Cala Agulla") && h.contains("Cala Mesquida") && h.contains("Sa Coma")
                && h.contains("Cala Millor") && h.contains("Morlanda") && h.contains("Es Trenc"));
        comprova("El nom passa per c:out: S&#039;Illot &amp; Cala Morlanda", h.contains("S&#039;Illot &amp; Cala Morlanda"));
        comprova("Cada nom enllaça a la fitxa amb c:url: /platges/platja?id=6", Pattern.compile("/platges/platja(;jsessionid=[^?\"]*)?\\?id=6\"").matcher(h).find());
        comprova("«Plena» surt dues vegades: Sa Coma i Es Trenc", compta(h, "Plena") == 2);
        comprova("El desplegable té «Tots» i els cinc municipis", compta(h, "<option") == 6);
        h = n.get("/platges?municipi=Capdepera").body();
        comprova("?municipi=Capdepera: Cala Agulla i Cala Mesquida, i no Es Trenc",
                h.contains("Cala Agulla") && h.contains("Cala Mesquida") && !h.contains("Es Trenc"));
        comprova("?municipi=Capdepera: Capdepera surt seleccionat al desplegable", Pattern.compile("value=\"Capdepera\"[^>]*selected").matcher(h).find());
        h = n.get("/platges?municipi=" + URLEncoder.encode("Sant Llorenç", StandardCharsets.UTF_8)).body();
        comprova("?municipi=Sant Llorenç (amb ç): Sa Coma, i no Cala Agulla", h.contains("Sa Coma") && !h.contains("Cala Agulla"));

        System.out.println("── Part 3: /platja?id=...");
        r = n.get("/platja?id=6");
        comprova("/platja?id=6 dona 200 amb Es Trenc i Campos", r.statusCode() == 200 && r.body().contains("Es Trenc") && r.body().contains("Campos"));
        comprova("/platja?id=99 dona 404", r.statusCode() == 200 && n.get("/platja?id=99").statusCode() == 404);
        comprova("/platja?id=abc dona 400", n.get("/platja?id=abc").statusCode() == 400);
        comprova("/platja, sense id, dona 400", n.get("/platja").statusCode() == 400);
    }
}
