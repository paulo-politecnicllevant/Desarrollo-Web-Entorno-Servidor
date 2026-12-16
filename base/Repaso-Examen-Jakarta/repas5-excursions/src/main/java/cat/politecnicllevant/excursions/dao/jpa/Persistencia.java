package cat.politecnicllevant.excursions.dao.jpa;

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
 * D'aquí surt l'EntityManagerFactory, si triau JPA. Es crea la primera vegada que algú la necessita,
 * i es tanca quan Tomcat atura l'aplicació.
 */
@WebListener
public class Persistencia implements ServletContextListener {

    private static EntityManagerFactory fabrica;

    static synchronized EntityManagerFactory fabrica() {
        if (fabrica == null) {
            fabrica = Persistence.createEntityManagerFactory("excursions");    // el nom de persistence.xml
        }
        return fabrica;
    }

    @Override
    public synchronized void contextDestroyed(ServletContextEvent event) {
        if (fabrica != null) {
            fabrica.close();
        }
        try {
            for (Driver controlador : Collections.list(DriverManager.getDrivers())) {
                DriverManager.deregisterDriver(controlador);
            }
        } catch (SQLException e) {
            event.getServletContext().log("No s'ha pogut llevar el controlador", e);
        }
    }
}
