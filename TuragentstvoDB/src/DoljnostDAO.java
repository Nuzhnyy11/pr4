import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class DoljnostDAO {
    public List<Doljnost> getAllDoljnosti() {
        List<Doljnost> doljnosti = new ArrayList<>();
        String sql = "SELECT * FROM doljnost ORDER BY id_doljn";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                doljnosti.add(new Doljnost(
                        rs.getInt("id_doljn"),
                        rs.getString("name"),
                        rs.getString("objazannosty"),
                        rs.getDouble("oklad")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doljnosti;
    }
}
