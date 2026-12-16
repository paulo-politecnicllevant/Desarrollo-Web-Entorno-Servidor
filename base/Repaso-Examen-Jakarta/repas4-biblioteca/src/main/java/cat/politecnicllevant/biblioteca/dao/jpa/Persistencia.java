package cat.politecnicllevant.biblioteca.dao.jpa;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collections;

/**
 * Fa el paper de BaseDeDades a dao.jdbc: d'aquí surt tot el que parla amb MySQL.
 * La fàbrica es crea la primera vegada que algú la necessita, i es tanca quan Tomcat atura l'aplicació.
 */
@WebListener
public class Persistencia implements ServletContextListener {

    private static EntityManagerFactory fabrica;

    static synchronized EntityManagerFactory fabrica() {
        if (fabrica == null) {
            fabrica = Persistence.createEntityManagerFactory("biblioteca");    // el nom de persistence.xml
        }
        return fabrica;
    }

    @Override
    public synchronized void contextDestroyed(ServletContextEvent event) {
        if (fabrica != null) {
            fabrica.close();
        }
        // El controlador de MySQL es va registrar tot sol. El llevam perquè cada recàrrega no deixi res enrere
        try {
            for (Driver controlador : Collections.list(DriverManager.getDrivers())) {
                DriverManager.deregisterDriver(controlador);
            }
        } catch (SQLException e) {
            event.getServletContext().log("No s'ha pogut llevar el controlador", e);
        }
    }
}
