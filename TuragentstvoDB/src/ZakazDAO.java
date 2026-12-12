import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZakazDAO {
    public List<Zakazy> getAllZakazy() {
        List<Zakazy> zakazy = new ArrayList<>();
        String sql = "SELECT z.id_zakaza, "
                   + "CONCAT(s.fam, ' ', s.name) AS sotr_fio, "
                   + "CONCAT(c.fam, ' ', c.name) AS client_fio, "
                   + "CONCAT(t.strana, ', ', t.nazvanie) AS tur_name, "
                   + "z.data_zakaza, z.kol_turistov, z.summa "
                   + "FROM zakazy z "
                   + "JOIN sotr s ON z.id_sotr = s.id_sotr "
                   + "JOIN clients c ON z.id_client = c.id_client "
                   + "JOIN tur t ON z.id_tur = t.id_tur "
                   + "ORDER BY z.id_zakaza";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                zakazy.add(new Zakazy(
                        rs.getInt("id_zakaza"),
                        rs.getString("sotr_fio"),
                        rs.getString("client_fio"),
                        rs.getString("tur_name"),
                        rs.getDate("data_zakaza"),
                        rs.getInt("kol_turistov"),
                        rs.getDouble("summa")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return zakazy;
    }
}
