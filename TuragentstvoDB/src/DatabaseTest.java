import java.sql.*;

/**
 * Автоматические проверки ПП (запускать как Java Application при работающем MySQL).
 * Выводит для каждой проверки «OK» или «FAIL» и итог.
 */
public class DatabaseTest {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "OK   " : "FAIL ") + name);
        if (ok) passed++; else failed++;
    }

    private static int scalar(Connection c, String sql) throws SQLException {
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1);
        }
    }

    public static void main(String[] args) {
        // 1. Подключение
        boolean connected = Database.testConnection();
        check("Т1  Подключение к БД", connected);
        if (!connected) { System.out.println("Дальнейшие проверки невозможны."); return; }

        // 2. DAO возвращают не менее 10 записей
        check("Т2  Должности: >= 10 записей", new DoljnostDAO().getAllDoljnosti().size() >= 10);
        check("Т3  Сотрудники: >= 10 записей", new SotrDAO().getAllSotrudniki().size() >= 10);
        check("Т4  Клиенты: >= 10 записей", new ClientDAO().getAllClients().size() >= 10);
        check("Т5  Туры: >= 10 записей", new TurDAO().getAllTury().size() >= 10);
        check("Т6  Заказы: >= 10 записей", new ZakazDAO().getAllZakazy().size() >= 10);

        try (Connection c = Database.getConnection()) {
            // 3. Целостность данных
            check("Т7  У всех сотрудников указана должность",
                    new SotrDAO().getAllSotrudniki().stream().noneMatch(s -> s.getDoljnost() == null));
            check("Т8  Заказов столько же в JOIN-запросе, сколько в таблице",
                    new ZakazDAO().getAllZakazy().size() == scalar(c, "SELECT COUNT(*) FROM zakazy"));
            check("Т9  Сумма заказа = цена тура * число туристов",
                    scalar(c, "SELECT COUNT(*) FROM zakazy z JOIN tur t ON t.id_tur=z.id_tur "
                            + "WHERE z.summa <> t.cena * z.kol_turistov") == 0);

            // 4. Проверка внешних ключей (с откатом изменений)
            c.setAutoCommit(false);
            boolean blocked;
            try (Statement st = c.createStatement()) {
                st.executeUpdate("INSERT INTO zakazy (id_sotr,id_client,id_tur,data_zakaza,kol_turistov,summa) "
                        + "VALUES (1, 9999, 1, '2026-11-01', 1, 78000)");
                blocked = false;
            } catch (SQLException e) {
                blocked = true;
            }
            c.rollback();
            check("Т10 Заказ с несуществующим клиентом отклоняется", blocked);

            try (Statement st = c.createStatement()) {
                st.executeUpdate("DELETE FROM doljnost WHERE id_doljn = 1");
                blocked = false;
            } catch (SQLException e) {
                blocked = true;
            }
            c.rollback();
            check("Т11 Нельзя удалить должность, на которую ссылаются сотрудники", blocked);
        } catch (SQLException e) {
            check("Т7–Т11 Выполнение SQL-проверок: " + e.getMessage(), false);
        }

        System.out.println("-----");
        System.out.println("Пройдено: " + passed + ", не пройдено: " + failed);
    }
}
