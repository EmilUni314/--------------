package carconfigurator;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.InputEvent;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainFrame extends JFrame {

    private static final String MODEL_95NG = "Saab 9-5 NG";
    private static final String MODEL_93 = "Saab 9-3";
    private static final String[] MODELS = {MODEL_95NG, MODEL_93};

    private static final String[] TRIM_LEVELS = {"Linear", "Vector", "Aero"};
    private static final String[] FUEL_TYPES = {"Бензин", "Дизел"};

    private static final String[] PETROL_ENGINES_95NG = {
            "1.6 Turbo 180hp", "2.0 Turbo 220hp", "2.8 V6 Turbo 330hp"};
    private static final String[] DIESEL_ENGINES_95NG = {
            "2.0 TID 160hp", "2.0 TTiD 190hp", "2.9 TID 348hp"};
    private static final String[] TRANSMISSIONS_95NG = {"Ръчна", "Автоматична"};
    private static final String[] BODY_STYLES_95NG = {"Седан", "Комби"};

    private static final String[] PETROL_ENGINES_93 = {
            "1.8t 150hp", "2.0t 175hp", "2.0T 210hp",
            "1.8t BioPower 150/172hp", "2.0t BioPower 175/200hp",
            "2.0t BioPower 163hp (A20NFT)", "2.0t BioPower 220hp (A20NFT)",
            "2.8T V6 XWD 280hp"};
    private static final String[] DIESEL_ENGINES_93 = {
            "1.9 TiD 120hp", "1.9 TiD 150hp",
            "1.9 TTiD 130hp", "1.9 TTiD 160hp", "1.9 TTiD 180hp"};
    /** Двигатели на 9-3, които се предлагат с 5-степенна ръчна кутия. */
    private static final List<String> FIVE_SPEED_ENGINES_93 = Arrays.asList(
            "1.8t 150hp", "1.8t BioPower 150/172hp", "1.9 TiD 120hp");
    private static final String[] TRANSMISSIONS_93_FIVE_SPEED = {
            "5-степенна ръчна", "6-степенен автоматик"};
    private static final String[] TRANSMISSIONS_93_SIX_SPEED = {
            "6-степенна ръчна", "6-степенен автоматик"};
    private static final String[] BODY_STYLES_93 = {"Седан", "Комби", "Кабриолет"};

    private static final String[] EXTERIOR_COLORS = {
            "Черен", "Бял", "Сив", "Син", "Червен", "Зелен"};
    private static final String[] INTERIOR_MATERIALS = {"Плат", "Полукожен", "Пълна кожа"};
    private static final String[] INTERIOR_COLORS = {"Черен", "Бежов", "Бял", "Сив", "Кафяв"};
    private static final String[] INTERIOR_TRIMS = {
            "Карбон", "Светъл махагон", "Тъмен махагон", "Алуминиева линия"};
    private static final String[] INFOTAINMENT_OPTIONS = {"Радио", "Навигация"};
    private static final String[] CLIMATE_OPTIONS = {"Климатроник", "Без климатроник"};
    private static final String[] CRUISE_OPTIONS = {"Темпомат", "Без темпомат"};

    private static final String FUEL_DIESEL = "Дизел";
    private static final String TRIM_AERO = "Aero";
    private static final String AERO_DEFAULT_MATERIAL = "Пълна кожа";
    private static final String AERO_DEFAULT_INFOTAINMENT = "Навигация";

    private static final String[] FORM_LABELS = {
            "Модел:", "Ниво на оборудване:", "Гориво:", "Двигател:", "Скоростна кутия:",
            "Каросерия:", "Цвят на екстериора:", "Материал на интериора:",
            "Цвят на интериора:", "Декоративни лайсни:", "Инфотейнмънт:",
            "Климатроник:", "Темпомат:"};

    private static final String[] TABLE_COLUMNS = {
            "Id", "Модел", "Ниво", "Гориво", "Двигател", "Скоростна кутия", "Каросерия",
            "Цвят екстериор", "Материал интериор", "Цвят интериор", "Декор. лайсни",
            "Инфотейнмънт", "Климатроник", "Темпомат"};

    private static final int TAB_ADD = 0;
    private static final int TAB_LIST = 1;
    private static final int TAB_EDIT = 2;
    private static final int TAB_ABOUT = 3;

    private final DatabaseManager dbManager = new DatabaseManager();
    private JTabbedPane tabbedPane;

    private ConfigForm addForm;

    private DefaultTableModel listTableModel;
    private JTable listTable;

    private DefaultTableModel editTableModel;
    private JTable editTable;
    private final List<CarConfiguration> editRecords = new ArrayList<>();
    private int selectedId = -1;
    private JLabel editIdLabel;
    private ConfigForm editForm;

    public MainFrame() {
        super("Конфигуратор на автомобили – Saab 9-5 NG / 9-3");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 780);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);

        setJMenuBar(createMenuBar());

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Добавяне (INSERT)", createAddTab());
        tabbedPane.addTab("Списък (SELECT)", createListTab());
        tabbedPane.addTab("Редактиране / Изтриване (UPDATE / DELETE)", createEditTab());
        tabbedPane.addTab("About", new AboutPanel());
        add(tabbedPane, BorderLayout.CENTER);

        refreshAllData();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Файл");
        JMenuItem refreshItem = new JMenuItem("Обнови данни");
        refreshItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));
        refreshItem.addActionListener(e -> {
            if (refreshAllData()) {
                JOptionPane.showMessageDialog(this, "Данните са обновени успешно.",
                        "Обновяване", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        JMenuItem exitItem = new JMenuItem("Изход");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> {
            dispose();
            System.exit(0);
        });
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu operationsMenu = new JMenu("Операции");
        JMenuItem addItem = new JMenuItem("Добави (INSERT)");
        addItem.addActionListener(e -> {
            tabbedPane.setSelectedIndex(TAB_ADD);
            addForm.model.requestFocusInWindow();
        });
        JMenuItem showAllItem = new JMenuItem("Покажи всички (SELECT)");
        showAllItem.addActionListener(e -> {
            tabbedPane.setSelectedIndex(TAB_LIST);
            refreshAllData();
        });
        JMenuItem editItem = new JMenuItem("Редактирай (UPDATE)");
        editItem.addActionListener(e -> {
            tabbedPane.setSelectedIndex(TAB_EDIT);
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this,
                        "Изберете ред от таблицата, за да редактирате записа.",
                        "Редактиране", JOptionPane.INFORMATION_MESSAGE);
            } else {
                updateRecord();
            }
        });
        JMenuItem deleteItem = new JMenuItem("Изтрий (DELETE)");
        deleteItem.addActionListener(e -> {
            tabbedPane.setSelectedIndex(TAB_EDIT);
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this,
                        "Изберете ред от таблицата, който да бъде изтрит.",
                        "Изтриване", JOptionPane.INFORMATION_MESSAGE);
            } else {
                deleteRecord();
            }
        });
        operationsMenu.add(addItem);
        operationsMenu.add(showAllItem);
        operationsMenu.add(editItem);
        operationsMenu.add(deleteItem);

        JMenu helpMenu = new JMenu("Помощ");
        JMenuItem aboutItem = new JMenuItem("За програмата (About)");
        aboutItem.addActionListener(e -> tabbedPane.setSelectedIndex(TAB_ABOUT));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(operationsMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    private JPanel createAddTab() {
        addForm = new ConfigForm();

        JPanel form = createFormPanel(addForm.fields());
        form.setBorder(BorderFactory.createTitledBorder("Нова конфигурация"));

        JButton saveButton = new JButton("Запиши");
        saveButton.addActionListener(e -> insertRecord());
        JButton clearButton = new JButton("Изчисти");
        clearButton.addActionListener(e -> addForm.clear());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttons.add(saveButton);
        buttons.add(clearButton);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        wrapper.add(form, BorderLayout.NORTH);
        wrapper.add(buttons, BorderLayout.CENTER);
        return wrapper;
    }

    private void insertRecord() {
        CarConfiguration c = addForm.toConfiguration(0);
        try {
            if (dbManager.insertConfiguration(c)) {
                JOptionPane.showMessageDialog(this, "Конфигурацията е записана успешно!",
                        "Успех", JOptionPane.INFORMATION_MESSAGE);
                addForm.clear();
                refreshAllData();
            } else {
                JOptionPane.showMessageDialog(this, "Записът не беше добавен.",
                        "Грешка", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            showDatabaseError("Грешка при добавяне на запис", ex);
        }
    }

    private JPanel createListTab() {
        listTableModel = new DefaultTableModel(TABLE_COLUMNS, 0);
        listTable = createReadOnlyTable(listTableModel);
        listTable.setAutoCreateRowSorter(true);

        JButton refreshButton = new JButton("Обнови");
        refreshButton.addActionListener(e -> refreshAllData());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(refreshButton);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(listTable), BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createEditTab() {
        editTableModel = new DefaultTableModel(TABLE_COLUMNS, 0);
        editTable = createReadOnlyTable(editTableModel);
        editTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRowIntoForm();
            }
        });
        JScrollPane tableScroll = new JScrollPane(editTable);
        tableScroll.setPreferredSize(new Dimension(800, 200));
        tableScroll.setBorder(BorderFactory.createTitledBorder("Изберете запис"));

        editIdLabel = new JLabel("Няма избран запис");
        editIdLabel.setFont(editIdLabel.getFont().deriveFont(Font.BOLD));

        editForm = new ConfigForm();
        JPanel form = createFormPanel(editForm.fields());

        JPanel formWrapper = new JPanel(new BorderLayout(5, 5));
        formWrapper.setBorder(BorderFactory.createTitledBorder("Данни на избрания запис"));
        JPanel idPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idPanel.add(editIdLabel);
        formWrapper.add(idPanel, BorderLayout.NORTH);
        formWrapper.add(form, BorderLayout.CENTER);

        JButton updateButton = new JButton("Обнови запис");
        updateButton.addActionListener(e -> updateRecord());
        JButton deleteButton = new JButton("Изтрий");
        deleteButton.addActionListener(e -> deleteRecord());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttons.add(updateButton);
        buttons.add(deleteButton);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(formWrapper, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(tableScroll, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private void loadSelectedRowIntoForm() {
        int viewRow = editTable.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        int modelRow = editTable.convertRowIndexToModel(viewRow);
        if (modelRow < 0 || modelRow >= editRecords.size()) {
            return;
        }
        CarConfiguration c = editRecords.get(modelRow);
        selectedId = c.getId();
        editIdLabel.setText("Избран запис с Id: " + selectedId);
        editForm.load(c);
    }

    private void updateRecord() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Моля, първо изберете запис от таблицата.",
                    "Няма избран запис", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CarConfiguration c = editForm.toConfiguration(selectedId);
        try {
            if (dbManager.updateConfiguration(c)) {
                int id = selectedId;
                JOptionPane.showMessageDialog(this,
                        "Записът с Id " + id + " е обновен успешно!",
                        "Успех", JOptionPane.INFORMATION_MESSAGE);
                refreshAllData();
                reselectRowById(id);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Записът не беше намерен (възможно е да е изтрит).",
                        "Грешка", JOptionPane.ERROR_MESSAGE);
                refreshAllData();
            }
        } catch (SQLException ex) {
            showDatabaseError("Грешка при обновяване на запис", ex);
        }
    }

    private void deleteRecord() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Моля, първо изберете запис от таблицата.",
                    "Няма избран запис", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Сигурни ли сте, че искате да изтриете записа с Id " + selectedId + "?",
                "Потвърждение за изтриване",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (dbManager.deleteConfiguration(selectedId)) {
                JOptionPane.showMessageDialog(this, "Записът е изтрит успешно!",
                        "Успех", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Записът не беше намерен (възможно е вече да е изтрит).",
                        "Грешка", JOptionPane.ERROR_MESSAGE);
            }
            refreshAllData();
        } catch (SQLException ex) {
            showDatabaseError("Грешка при изтриване на запис", ex);
        }
    }

    private void clearEditSelection() {
        selectedId = -1;
        editIdLabel.setText("Няма избран запис");
        editForm.clear();
    }

    private void reselectRowById(int id) {
        for (int i = 0; i < editRecords.size(); i++) {
            if (editRecords.get(i).getId() == id) {
                int viewRow = editTable.convertRowIndexToView(i);
                editTable.setRowSelectionInterval(viewRow, viewRow);
                editTable.scrollRectToVisible(editTable.getCellRect(viewRow, 0, true));
                return;
            }
        }
    }

    private boolean refreshAllData() {
        try {
            List<CarConfiguration> all = dbManager.getAllConfigurations();
            fillTableModel(listTableModel, all);

            editTable.clearSelection();
            editRecords.clear();
            editRecords.addAll(all);
            fillTableModel(editTableModel, all);
            clearEditSelection();
            return true;
        } catch (SQLException ex) {
            showDatabaseError("Грешка при зареждане на данните", ex);
            return false;
        }
    }

    private void fillTableModel(DefaultTableModel model, List<CarConfiguration> data) {
        model.setRowCount(0);
        for (CarConfiguration c : data) {
            model.addRow(new Object[]{
                    c.getId(), c.getModelName(), c.getTrimLevel(), c.getFuelType(),
                    c.getEngine(), c.getTransmission(), c.getBodyStyle(),
                    c.getExteriorColor(), c.getInteriorMaterial(),
                    c.getInteriorColor(), c.getInteriorTrim(), c.getInfotainmentOption(),
                    c.getClimateControl(), c.getCruiseControl()});
        }
    }

    /**
     * Падащите менюта на една конфигурация и връзките между тях:
     * модел -> двигатели и каросерии; гориво -> двигатели; двигател -> скоростни кутии;
     * ниво "Aero" -> пълна кожа и навигация по подразбиране.
     */
    private final class ConfigForm {
        final JComboBox<String> model = new JComboBox<>(MODELS);
        final JComboBox<String> trim = new JComboBox<>(TRIM_LEVELS);
        final JComboBox<String> fuel = new JComboBox<>(FUEL_TYPES);
        final JComboBox<String> engine = new JComboBox<>();
        final JComboBox<String> transmission = new JComboBox<>();
        final JComboBox<String> body = new JComboBox<>();
        final JComboBox<String> exteriorColor = new JComboBox<>(EXTERIOR_COLORS);
        final JComboBox<String> interiorMaterial = new JComboBox<>(INTERIOR_MATERIALS);
        final JComboBox<String> interiorColor = new JComboBox<>(INTERIOR_COLORS);
        final JComboBox<String> interiorTrim = new JComboBox<>(INTERIOR_TRIMS);
        final JComboBox<String> infotainment = new JComboBox<>(INFOTAINMENT_OPTIONS);
        final JComboBox<String> climate = new JComboBox<>(CLIMATE_OPTIONS);
        final JComboBox<String> cruise = new JComboBox<>(CRUISE_OPTIONS);

        ConfigForm() {
            refreshModelDependentLists();

            model.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    refreshModelDependentLists();
                }
            });
            fuel.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    refreshEngines();
                }
            });
            engine.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    refreshTransmissions();
                }
            });
            trim.addItemListener(e -> {
                if (e.getStateChange() == ItemEvent.SELECTED && TRIM_AERO.equals(e.getItem())) {
                    interiorMaterial.setSelectedItem(AERO_DEFAULT_MATERIAL);
                    infotainment.setSelectedItem(AERO_DEFAULT_INFOTAINMENT);
                }
            });
        }

        /** Полетата в реда на FORM_LABELS. */
        JComponent[] fields() {
            return new JComponent[]{
                    model, trim, fuel, engine, transmission, body, exteriorColor,
                    interiorMaterial, interiorColor, interiorTrim, infotainment,
                    climate, cruise};
        }

        private void refreshModelDependentLists() {
            replaceItems(body, MODEL_93.equals(selected(model)) ? BODY_STYLES_93 : BODY_STYLES_95NG);
            refreshEngines();
        }

        private void refreshEngines() {
            replaceItems(engine, enginesFor(selected(model), selected(fuel)));
            refreshTransmissions();
        }

        private void refreshTransmissions() {
            replaceItems(transmission, transmissionsFor(selected(model), selected(engine)));
        }

        /** Попълва формата от запис (при избор на ред в таблицата за UPDATE). */
        void load(CarConfiguration c) {
            selectComboValue(model, c.getModelName());
            selectComboValue(trim, c.getTrimLevel());
            selectComboValue(fuel, c.getFuelType());
            refreshModelDependentLists();
            selectComboValue(engine, c.getEngine());
            refreshTransmissions();
            selectComboValue(transmission, c.getTransmission());
            selectComboValue(body, c.getBodyStyle());
            selectComboValue(exteriorColor, c.getExteriorColor());
            selectComboValue(interiorMaterial, c.getInteriorMaterial());
            selectComboValue(interiorColor, c.getInteriorColor());
            selectComboValue(interiorTrim, c.getInteriorTrim());
            selectComboValue(infotainment, c.getInfotainmentOption());
            selectComboValue(climate, c.getClimateControl());
            selectComboValue(cruise, c.getCruiseControl());
        }

        CarConfiguration toConfiguration(int id) {
            return new CarConfiguration(id,
                    selected(model), selected(trim), selected(fuel), selected(engine),
                    selected(transmission), selected(body), selected(exteriorColor),
                    selected(interiorMaterial), selected(interiorColor),
                    selected(infotainment), selected(climate), selected(cruise),
                    selected(interiorTrim));
        }

        void clear() {
            for (JComponent field : fields()) {
                @SuppressWarnings("unchecked")
                JComboBox<String> combo = (JComboBox<String>) field;
                if (combo.getItemCount() > 0) {
                    combo.setSelectedIndex(0);
                }
            }
            refreshModelDependentLists();
        }
    }

    private static String[] enginesFor(String model, String fuel) {
        boolean diesel = FUEL_DIESEL.equals(fuel);
        if (MODEL_93.equals(model)) {
            return diesel ? DIESEL_ENGINES_93 : PETROL_ENGINES_93;
        }
        return diesel ? DIESEL_ENGINES_95NG : PETROL_ENGINES_95NG;
    }

    private static String[] transmissionsFor(String model, String engine) {
        if (!MODEL_93.equals(model)) {
            return TRANSMISSIONS_95NG;
        }
        return FIVE_SPEED_ENGINES_93.contains(engine)
                ? TRANSMISSIONS_93_FIVE_SPEED
                : TRANSMISSIONS_93_SIX_SPEED;
    }

    /**
     * Сменя опциите на падащо меню. Ако досегашният избор съществува и в новия
     * списък, той се запазва; иначе се избира първата опция.
     */
    private static void replaceItems(JComboBox<String> combo, String[] items) {
        Object previous = combo.getSelectedItem();
        DefaultComboBoxModel<String> newModel = new DefaultComboBoxModel<>(items);
        if (previous != null && Arrays.asList(items).contains(previous.toString())) {
            newModel.setSelectedItem(previous);
        }
        combo.setModel(newModel);
    }

    /** Избира стойност в JComboBox; ако липсва в списъка (стари данни), я добавя. */
    private static void selectComboValue(JComboBox<String> combo, String value) {
        if (value == null) {
            return;
        }
        boolean found = false;
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (value.equals(combo.getItemAt(i))) {
                found = true;
                break;
            }
        }
        if (!found) {
            combo.addItem(value);
        }
        combo.setSelectedItem(value);
    }

    private static String selected(JComboBox<String> combo) {
        Object item = combo.getSelectedItem();
        return item == null ? "" : item.toString();
    }

    /** Подрежда полетата на формата в две колони (етикет + поле). */
    private JPanel createFormPanel(JComponent[] fields) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);

        for (int i = 0; i < fields.length; i++) {
            int row = i / 2;
            int col = (i % 2) * 2;

            gbc.gridx = col;
            gbc.gridy = row;
            gbc.weightx = 0;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.EAST;
            panel.add(new JLabel(FORM_LABELS[i]), gbc);

            gbc.gridx = col + 1;
            gbc.weightx = 1;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.WEST;
            panel.add(fields[i], gbc);
        }
        return panel;
    }

    private JTable createReadOnlyTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(22);
        table.getTableHeader().setReorderingAllowed(false);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        return table;
    }

    private void showDatabaseError(String title, SQLException ex) {
        System.err.println("[DB ERROR] " + title + ": " + ex.getMessage()
                + " (SQLState=" + ex.getSQLState() + ", code=" + ex.getErrorCode() + ")");
        JOptionPane.showMessageDialog(this,
                title + ":\n" + ex.getMessage()
                        + "\n\nПроверете настройките в DatabaseManager.java "
                        + "(CONNECTION_URL, DB_USER, DB_PASSWORD) и дали mssql-jdbc е добавен.",
                "Грешка в базата данни", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
