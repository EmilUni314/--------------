package carconfigurator;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class AboutPanel extends JPanel {

    private static final String STUDENT_NAME = "Емил Георгиев";
    private static final String FACULTY_NUMBER = "24180214";
    private static final String TOPIC =
            "Автомобилен конфигуратор Saab 9-5 NG и Saab 9-3";
    private static final String TECHNOLOGIES = "Java (Swing), JDBC, MS SQL Server";

    public AboutPanel() {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("За програмата", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 10, 25, 10);
        add(title, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(8, 10, 8, 10);

        addRow("Име:", STUDENT_NAME, 1, gbc);
        addRow("Факултетен номер:", FACULTY_NUMBER, 2, gbc);
        addRow("Тема на курсовата работа:", TOPIC, 3, gbc);
        addRow("Използвани технологии:", TECHNOLOGIES, 4, gbc);
    }

    private void addRow(String caption, String value, int row, GridBagConstraints gbc) {
        JLabel captionLabel = new JLabel(caption);
        captionLabel.setFont(captionLabel.getFont().deriveFont(Font.BOLD, 15f));
        gbc.gridx = 0;
        gbc.gridy = row;
        add(captionLabel, gbc);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.PLAIN, 15f));
        gbc.gridx = 1;
        add(valueLabel, gbc);
    }
}
