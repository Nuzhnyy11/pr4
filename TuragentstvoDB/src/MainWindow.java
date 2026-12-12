import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableSotr, tableDoljnosti, tableClients, tableTur, tableZakazy;

    public MainWindow() {
        super("Система управления турагентством");

        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Database.testConnection();


        tableSotr = new JTable();
        tableDoljnosti = new JTable();
        tableClients = new JTable();
        tableTur = new JTable();
        tableZakazy = new JTable();


        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Сотрудники", createTablePanel(tableSotr, "Сотрудники"));
        tabbedPane.addTab("Должности", createTablePanel(tableDoljnosti, "Должности"));
        tabbedPane.addTab("Клиенты", createTablePanel(tableClients, "Клиенты"));
        tabbedPane.addTab("Туры", createTablePanel(tableTur, "Туры"));
        tabbedPane.addTab("Заказы", createTablePanel(tableZakazy, "Заказы"));


        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");
        refreshButton.addActionListener(e -> loadAllData());
        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);


        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);


        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);  
        table.setRowHeight(22);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }


    private DefaultTableModel newModel(String... columns) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        for (String c : columns) model.addColumn(c);
        return model;
    }

    private void loadAllData() {
        loadSotrudniki();
        loadDoljnosti();
        loadClients();
        loadTur();
        loadZakazy();
    }

    private void loadSotrudniki() {
        List<Sotr> list = new SotrDAO().getAllSotrudniki();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Отчество", "Дата рождения", "Должность");
        for (Sotr s : list) {
            model.addRow(new Object[]{s.getIdSotr(), s.getFam(), s.getName(),
                    s.getOtchestvo(), s.getDateBirth(), s.getDoljnost()});
        }
        tableSotr.setModel(model);
    }

    private void loadDoljnosti() {
        List<Doljnost> list = new DoljnostDAO().getAllDoljnosti();
        DefaultTableModel model = newModel("ID", "Название", "Обязанности", "Оклад");
        for (Doljnost d : list) {
            model.addRow(new Object[]{d.getIdDoljn(), d.getName(), d.getObjazannosty(), d.getOklad()});
        }
        tableDoljnosti.setModel(model);
    }

    private void loadClients() {
        List<Clients> list = new ClientDAO().getAllClients();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Отчество", "Договор", "Телефон");
        for (Clients c : list) {
            model.addRow(new Object[]{c.getIdClient(), c.getFam(), c.getName(),
                    c.getOtchestvo(), c.getDogovor(), c.getTelefon()});
        }
        tableClients.setModel(model);
    }

    private void loadTur() {
        List<Tur> list = new TurDAO().getAllTury();
        DefaultTableModel model = newModel("ID", "Название", "Страна", "Отель", "Дата вылета", "Дней", "Цена");
        for (Tur t : list) {
            model.addRow(new Object[]{t.getIdTur(), t.getNazvanie(), t.getStrana(),
                    t.getOtel(), t.getDataVyleta(), t.getDney(), t.getCena()});
        }
        tableTur.setModel(model);
    }

    private void loadZakazy() {
        List<Zakazy> list = new ZakazDAO().getAllZakazy();
        DefaultTableModel model = newModel("ID", "Сотрудник", "Клиент", "Тур", "Дата заказа", "Туристов", "Сумма");
        for (Zakazy z : list) {
            model.addRow(new Object[]{z.getIdZakaza(), z.getSotrudnik(), z.getKlient(),
                    z.getTur(), z.getDataZakaza(), z.getKolTuristov(), z.getSumma()});
        }
        tableZakazy.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
