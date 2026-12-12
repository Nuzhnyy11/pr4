import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    public List<Clients> getAllClients() {
        List<Clients> clients = new ArrayList<>();
        String sql = "SELECT * FROM clients ORDER BY id_client";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                clients.add(new Clients(
                        rs.getInt("id_client"),
                        rs.getString("fam"),
                        rs.getString("name"),
                        rs.getString("otchestvo"),
                        rs.getString("telefon"),
                        rs.getString("dogovor")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }
}
