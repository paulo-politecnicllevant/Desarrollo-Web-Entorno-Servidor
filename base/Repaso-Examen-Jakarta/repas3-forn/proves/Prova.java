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
 *   docker compose exec tomcat java /apps/repas3-forn/proves/Prova.java
 * Ha de dir [OK] a totes les línies. Es pot executar tantes vegades com vulgueu.
 */
public class Prova {

    static final String BASE = "http://localhost:8080/forn";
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
                System.out.println("L'aplicació /forn no està desplegada. És dins la carpeta base? Està en marxa docker compose up?");
                return;
            }
            proves(args.length > 0 ? args[0].toUpperCase() : "");
        } catch (ConnectException e) {
            System.out.println("No es pot connectar amb Tomcat. Està en marxa docker compose up?");
            return;
        }
        System.out.println();
        System.out.println("Repàs 3" + (args.length > 0 ? ", part " + args[0].toUpperCase() : "") + ": " + bones + " de " + total);
    }

    static void proves(String part) throws Exception {
        Navegador a = new Navegador();

        System.out.println("── La cistella, a la sessió");
        comprova("GET /productes dona 200", a.get("/productes").statusCode() == 200);
        HttpResponse<String> r = a.post("/afegeix", "id", "ensaimada");
        comprova("Afegir una ensaïmada dona 302 a /productes", redirigeix(r, "/forn/productes"));
        a.post("/afegeix", "id", "ensaimada");
        a.post("/afegeix", "id", "cocarroi");
        boolean plena = a.get("/cistella").body().contains("6,80");
        comprova("Dues ensaïmades i un cocarroi: la cistella puja 6,80 €", plena);
        comprova("Un producte que no existeix dona 400", a.post("/afegeix", "id", "pa-de-figa").statusCode() == 400);
        comprova("Sense id dona 400", a.post("/afegeix").statusCode() == 400);
        comprova("Un altre client (una altra sessió) té la cistella buida", plena && new Navegador().get("/cistella").body().contains("La cistella és buida"));
        comprova("Un GET a /afegeix dona 405", a.get("/afegeix?id=coca").statusCode() == 405);

        System.out.println("── El filtre de /comanda/*");
        comprova("Sense entrar, confirmar redirigeix a /login", redirigeix(a.post("/comanda/confirma"), "/forn/login"));
        comprova("Sense entrar, /comanda/confirmada redirigeix a /login", redirigeix(a.get("/comanda/confirmada"), "/forn/login"));

        System.out.println("── Entrar");
        r = a.post("/login", "nom", "anna", "contrasenya", "dolenta");
        comprova("Una contrasenya dolenta dona 401, i el nom hi continua", r.statusCode() == 401 && r.body().contains("value=\"anna\""));
        String abans = a.sessio();
        r = a.post("/login", "nom", "anna", "contrasenya", "anna123");
        comprova("Una contrasenya bona dona 302 a /cistella", redirigeix(r, "/forn/cistella"));
        comprova("L'id de la sessió canvia en entrar", !abans.isEmpty() && !a.sessio().isEmpty() && !abans.equals(a.sessio()));
        comprova("En entrar no es perd la cistella", a.get("/cistella").body().contains("6,80"));

        System.out.println("── Confirmar la comanda");
        r = a.post("/comanda/confirma");
        comprova("Confirmar dona 302 a /comanda/confirmada", redirigeix(r, "/forn/comanda/confirmada"));
        r = a.get("/comanda/confirmada");
        boolean confirmada = r.statusCode() == 200 && r.body().contains("anna") && r.body().contains("6,80");
        comprova("La comanda confirmada és d'anna, i puja 6,80 €", confirmada);
        comprova("Després de confirmar, la cistella és buida", confirmada && a.get("/cistella").body().contains("La cistella és buida"));
        comprova("Confirmar una cistella buida redirigeix a /cistella", redirigeix(a.post("/comanda/confirma"), "/forn/cistella"));

        System.out.println("── Sortir");
        comprova("Un GET a /logout dona 405", a.get("/logout").statusCode() == 405);
        comprova("Sortir (POST) dona 302 a /productes", redirigeix(a.post("/logout"), "/forn/productes"));
        comprova("Després de sortir, /comanda/confirmada torna a redirigir a /login", redirigeix(a.get("/comanda/confirmada"), "/forn/login"));
    }
}
