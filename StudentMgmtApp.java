import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class StudentMgmtApp {
    private String[] colName = new String[]{"Delete", "ID", "Name", "Age", "Standard"};
    private static Object[][] studentList = new Object[][]{{false, 1, "Shubham", 23, 12}};
    private DefaultTableModel studentModel;
    private JTable studentTable;

    private StudentMgmtApp() {
        JFrame jframe = new JFrame("Student Management Application");
        jframe.setBounds(500, 500, 600, 350);
        jframe.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        CreateUpdateStudentPanel createUpdateStudentPanel = new CreateUpdateStudentPanel();
        ReadDeleteStudentPanel readDeleteStudentPanel = new ReadDeleteStudentPanel();

        tabbedPane.addTab("📝 Add Student", createUpdateStudentPanel);
        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        tabbedPane.addTab("📋 View/Delete", readDeleteStudentPanel);
        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);

        jframe.setContentPane(tabbedPane);
        jframe.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentMgmtApp::new);
    }

    private static JTextField addLabelAndTextField(String labelText, int yPos, Container containingPanel) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        GridBagConstraints gbcLabel = new GridBagConstraints();
        gbcLabel.fill = GridBagConstraints.BOTH;
        gbcLabel.insets = new Insets(5, 5, 5, 5);
        gbcLabel.gridx = 0;
        gbcLabel.gridy = yPos;
        containingPanel.add(label, gbcLabel);

        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.PLAIN, 13));
        GridBagConstraints gbcField = new GridBagConstraints();
        gbcField.fill = GridBagConstraints.BOTH;
        gbcField.insets = new Insets(5, 0, 5, 10);
        gbcField.gridx = 1;
        gbcField.gridy = yPos;
        containingPanel.add(textField, gbcField);
        textField.setColumns(10);
        return textField;
    }

    private static JButton addButton(String btnText, int yPos, Container containingPanel) {
        JButton button = new JButton(btnText);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        GridBagConstraints gbcButton = new GridBagConstraints();
        gbcButton.fill = GridBagConstraints.BOTH;
        gbcButton.insets = new Insets(5, 5, 5, 5);
        gbcButton.gridx = 0;
        gbcButton.gridy = yPos;
        containingPanel.add(button, gbcButton);
        return button;
    }

    private static void append(Object[][] array, Object[] value) {
        Object[][] result = Arrays.copyOf(array, array.length + 1);
        result[result.length - 1] = value;
        StudentMgmtApp.studentList = result;
    }

    public class CreateUpdateStudentPanel extends JPanel {
        private JTextField idTextField;
        private JTextField nameTextField;
        private JTextField ageTextField;
        private JTextField stdTextField;

        CreateUpdateStudentPanel() {
            setLayout(new GridBagLayout());
            setBackground(new Color(245, 245, 250));
            setBorder(new CompoundBorder(new EmptyBorder(15, 15, 15, 15), BorderFactory.createTitledBorder("Create Student")));

            GridBagLayout layout = new GridBagLayout();
            layout.columnWidths = new int[]{100, 200};
            layout.rowHeights = new int[]{30, 30, 30, 30, 40};
            layout.columnWeights = new double[]{0.0, 1.0};
            layout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
            setLayout(layout);

            idTextField = StudentMgmtApp.addLabelAndTextField("ID: ", 0, this);
            nameTextField = StudentMgmtApp.addLabelAndTextField("Name: ", 1, this);
            ageTextField = StudentMgmtApp.addLabelAndTextField("Age: ", 2, this);
            stdTextField = StudentMgmtApp.addLabelAndTextField("Standard: ", 3, this);

            JButton createStudentBtn = StudentMgmtApp.addButton("Create Student", 4, this);
            createStudentBtn.addActionListener(e -> createStudent());
        }

        private void createStudent() {
            String studentId = idTextField.getText().trim();
            String studentName = nameTextField.getText().trim();
            String studentAge = ageTextField.getText().trim();
            String studentStd = stdTextField.getText().trim();

            Object[] studentData = new Object[]{false, studentId, studentName, studentAge, studentStd};
            StudentMgmtApp.append(StudentMgmtApp.studentList, studentData);
            studentModel.addRow(studentData);

            idTextField.setText("");
            nameTextField.setText("");
            ageTextField.setText("");
            stdTextField.setText("");
        }
    }

    public class ReadDeleteStudentPanel extends JPanel {
        ReadDeleteStudentPanel() {
            setLayout(new BorderLayout(10, 10));
            setBorder(new CompoundBorder(new EmptyBorder(10, 10, 10, 10), BorderFactory.createTitledBorder("Student Records")));

            JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topPanel.setBackground(Color.WHITE);

            JButton deleteButton = new JButton("Delete Selected");
            deleteButton.setFont(new Font("Arial", Font.BOLD, 12));
            deleteButton.setBackground(new Color(220, 20, 60));
            deleteButton.setForeground(Color.WHITE);
            deleteButton.addActionListener(e -> deleteStudent());
            topPanel.add(deleteButton);

            add(topPanel, BorderLayout.NORTH);

            studentModel = new DefaultTableModel(StudentMgmtApp.studentList, colName);
            studentTable = new JTable(studentModel) {
                public Class<?> getColumnClass(int column) {
                    switch (column) {
                        case 0: return Boolean.class;
                        case 1:
                        case 2:
                        case 3:
                        case 4: return String.class;
                        default: return Object.class;
                    }
                }
            };
            studentTable.setRowHeight(25);
            studentTable.setFont(new Font("Arial", Font.PLAIN, 13));
            studentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
            JScrollPane scrollPane = new JScrollPane(studentTable);
            add(scrollPane, BorderLayout.CENTER);
        }

        private void deleteStudent() {
            DefaultTableModel model = (DefaultTableModel) studentTable.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                Boolean checked = (Boolean) model.getValueAt(i, 0);
                if (checked != null && checked) {
                    model.removeRow(i);
                    i--;
                }
            }
        }
    }
}
