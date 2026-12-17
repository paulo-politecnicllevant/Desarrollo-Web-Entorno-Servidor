package cat.politecnicllevant.excursions.dao.jdbc;

import cat.politecnicllevant.excursions.dao.ExcursioDao;
import cat.politecnicllevant.excursions.model.Excursio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Les excursions a MySQL, amb JDBC. */
public class ExcursioDaoJdbcImpl implements ExcursioDao {

    @Override
    public List<Excursio> getAll() {
        String sql = "SELECT * FROM excursio ORDER BY dia";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql);
                ResultSet files = query.executeQuery()
        ) {
            List<Excursio> excursions = new ArrayList<>();
            while (files.next()) {
                Excursio e = new Excursio();
                e.setId(files.getInt("id"));
                e.setNom(files.getString("nom"));
                e.setZona(files.getString("zona"));
                e.setDia(files.getObject("dia", LocalDate.class));     // DATE → LocalDate
                e.setPlaces(files.getInt("places"));
                e.setInscrits(files.getInt("inscrits"));
                excursions.add(e);
            }
            return excursions;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void insert(Excursio excursio) {
        String sql = "INSERT INTO excursio (nom, zona, dia, places, inscrits) VALUES (?, ?, ?, ?, ?)";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setString(1, excursio.getNom());
            query.setString(2, excursio.getZona());
            query.setObject(3, excursio.getDia());          // LocalDate → DATE
            query.setInt(4, excursio.getPlaces());
            query.setInt(5, excursio.getInscrits());
            query.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean apunta(int id) {
        // La condició «queden places» és dins el mateix UPDATE: dues persones alhora no poden agafar la darrera plaça
        String sql = "UPDATE excursio SET inscrits = inscrits + 1 WHERE id = ? AND inscrits < places";
        try (
                Connection conn = BaseDeDades.connexio();
                PreparedStatement query = conn.prepareStatement(sql)
        ) {
            query.setInt(1, id);
            return query.executeUpdate() == 1;      // 0 files: no existeix, o és completa
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
