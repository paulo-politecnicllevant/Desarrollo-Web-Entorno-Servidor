package cat.politecnicllevant.excursions.dao.jdbc;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/** D'aquí surten les connexions a MySQL, si triau JDBC. Sense public: només per als DAO d'aquest paquet. */
final class BaseDeDades {

    private static final MysqlDataSource FONT = new MysqlDataSource();

    static {
        FONT.setUrl("jdbc:mysql://mysql:3306/excursions");
        FONT.setUser("dwes");
        FONT.setPassword("dwes");
    }

    private BaseDeDades() {
    }

    static Connection connexio() throws SQLException {
        return FONT.getConnection();
    }
}
