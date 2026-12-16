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
 * PART A. Els llibres a MySQL, amb JDBC. getAll i llegeix ja hi són, com a model: feis la resta de mètodes.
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
        throw new UnsupportedOperationException("Falta fer getById (part A)");
    }

    @Override
    public List<Llibre> cerca(String text) {
        throw new UnsupportedOperationException("Falta fer cerca (part A)");
    }

    @Override
    public void insert(Llibre llibre) {
        throw new UnsupportedOperationException("Falta fer insert (part A)");
    }

    @Override
    public boolean delete(int id) {
        throw new UnsupportedOperationException("Falta fer delete (part A)");
    }

    @Override
    public boolean canviaPrestec(int id) {
        throw new UnsupportedOperationException("Falta fer canviaPrestec (part A)");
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
