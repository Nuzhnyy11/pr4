import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class SotrDAO {
    public List<Sotr> getAllSotrudniki() {
        List<Sotr> sotrudniki = new ArrayList<>();
        String sql = "SELECT s.*, d.name AS doljnost_name FROM sotr s "
                   + "LEFT JOIN doljnost d ON s.doljnost = d.id_doljn ORDER BY s.id_sotr";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sotrudniki.add(new Sotr(
                        rs.getInt("id_sotr"),
                        rs.getString("fam"),
                        rs.getString("name"),
                        rs.getString("otchestvo"),
                        rs.getDate("date_birth"),
                        rs.getString("doljnost_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sotrudniki;
    }
}
