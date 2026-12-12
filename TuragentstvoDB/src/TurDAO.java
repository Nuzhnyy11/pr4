import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class TurDAO {
    public List<Tur> getAllTury() {
        List<Tur> tury = new ArrayList<>();
        String sql = "SELECT * FROM tur ORDER BY id_tur";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tury.add(new Tur(
                        rs.getInt("id_tur"),
                        rs.getString("nazvanie"),
                        rs.getString("strana"),
                        rs.getString("otel"),
                        rs.getDate("data_vyleta"),
                        rs.getInt("dney"),
                        rs.getDouble("cena")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tury;
    }
}
