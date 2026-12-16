package cat.politecnicllevant.biblioteca.dao.jdbc;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/** D'aquí surten les connexions a MySQL. Sense public: només la fan servir els DAO de JDBC. */
final class BaseDeDades {

    private static final MysqlDataSource FONT = new MysqlDataSource();

    static {
        FONT.setUrl("jdbc:mysql://mysql:3306/biblioteca");     // mysql: el nom del servei a compose.yaml
        FONT.setUser("dwes");
        FONT.setPassword("dwes");
    }

    private BaseDeDades() {
    }

    static Connection connexio() throws SQLException {
        return FONT.getConnection();
    }
}
