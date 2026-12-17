package cat.politecnicllevant.biblioteca.dao.jdbc;

import cat.politecnicllevant.biblioteca.dao.LlibreDao;
import cat.politecnicllevant.biblioteca.model.Llibre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * PART A. Els llibres a MySQL, amb JDBC.
 * Cada mètode obre una connexió i la tanca: el try-with-resources tanca Connection, PreparedStatement i ResultSet
 * encara que hi hagi una excepció. Els valors sempre van amb ?, mai enganxats al text del SQL.
 */
public class LlibreDaoJdbcImpl implements LlibreDao {

    @Override
    public List<Llibre> getAll() {
        String sql = "SELECT * FROM llibre ORDER BY titol";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql);
                ResultSet files = query.executeQuery()
        ) {
            List<Llibre> llibres = new ArrayList<>();
            while (files.next()) {
                llibres.add(llegeix(files));
            }
            return llibres;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Llibre getById(int id) {
        String sql = "SELECT * FROM llibre WHERE id = ?";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setInt(1, id);
            try (ResultSet files = query.executeQuery()) {
                // Per clau primària hi ha una fila o cap: if, no while
                return files.next() ? llegeix(files) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Llibre> cerca(String text) {
        String sql = "SELECT * FROM llibre WHERE titol LIKE ? OR autor LIKE ? ORDER BY titol";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            // Els % van dins el valor, no dins el SQL. El text de l'usuari continua anant amb ?
            String patro = "%" + text + "%";
            query.setString(1, patro);
            query.setString(2, patro);
            try (ResultSet files = query.executeQuery()) {
                List<Llibre> llibres = new ArrayList<>();
                while (files.next()) {
                    llibres.add(llegeix(files));
                }
                return llibres;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void insert(Llibre llibre) {
        // Sense id: el posa MySQL
        String sql = "INSERT INTO llibre (titol, autor, any_edicio, prestat) VALUES (?, ?, ?, ?)";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setString(1, llibre.getTitol());
            query.setString(2, llibre.getAutor());
            query.setInt(3, llibre.getAny());
            query.setBoolean(4, llibre.isPrestat());
            query.executeUpdate();          // executeUpdate: no llegeix files, en canvia
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM llibre WHERE id = ?";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setInt(1, id);
            return query.executeUpdate() == 1;      // quantes files ha esborrat: 1 o 0
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean canviaPrestec(int id) {
        // Un sol UPDATE, sense SELECT abans: NOT canvia TRUE per FALSE i al revés
        String sql = "UPDATE llibre SET prestat = NOT prestat WHERE id = ?";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setInt(1, id);
            return query.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /** Copia la fila on és el ResultSet a un Llibre nou. Les columnes només es copien en aquest lloc. */
    private Llibre llegeix(ResultSet files) throws SQLException {
        Llibre llibre = new Llibre();
        llibre.setId(files.getInt("id"));
        llibre.setTitol(files.getString("titol"));
        llibre.setAutor(files.getString("autor"));
        llibre.setAny(files.getInt("any_edicio"));
        llibre.setPrestat(files.getBoolean("prestat"));
        return llibre;
    }
}
