
	import java.sql.Connection;

	import java.sql.ResultSet;

	import java.sql.SQLException;

	import java.sql.Statement;



	public class Main2 {

	    private static final String[] TABLES = {"doljnost", "sotr", "clients", "tur", "zakazy"};

	    private static final String[] TITLES = {"Должности", "Сотрудники", "Клиенты", "Туры", "Заказы"};



	    public static void main(String[] args) {

	        System.out.println("=== Main02: чтение таблиц БД «Турагентство» ===");

	        try (Connection conn = Database.getConnection()) {

	            System.out.println("Подключение к БД успешно! Открыто соединений: 1");

	            System.out.println();

	            int total = 0;

	            for (int i = 0; i < TABLES.length; i++) {

	                int rows = countRows(conn, TABLES[i]);

	                total += rows;

	                System.out.printf("%-12s (%-9s): %d строк%n", TITLES[i], TABLES[i], rows);

	            }

	            System.out.println("-----------------------------------");

	            System.out.println("Всего строк в 5 таблицах: " + total);

	            printOrdersSummary(conn);

	        } catch (SQLException e) {

	            System.out.println("Ошибка работы с БД: " + e.getMessage());

	        }

	    }



	    private static int countRows(Connection conn, String table) throws SQLException {

	        try (Statement st = conn.createStatement();

	             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table)) {

	            rs.next();

	            return rs.getInt(1);

	        }

	    }



	    private static void printOrdersSummary(Connection conn) throws SQLException {

	        String sql = "SELECT COUNT(*), SUM(kol_turistov), SUM(summa) FROM zakazy";

	        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

	            if (rs.next()) {

	                System.out.println();

	                System.out.println("Заказов: " + rs.getInt(1) + ", туристов: " + rs.getInt(2)

	                        + ", общая сумма: " + rs.getLong(3) + " руб.");

	            }

	        }

	    }

	}

