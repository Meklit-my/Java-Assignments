import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class NotePad {

    static DefaultListModel<String> listModel = new DefaultListModel<>();
    static JList<String> noteList = new JList<>(listModel);
    static JTextField titleField = new JTextField();
    static JTextField searchField = new JTextField(15);
    static JTextArea bodyArea = new JTextArea();
    static List<String[]> notes = new ArrayList<>();
    static int selectedId = -1;

    public static void main(String[] args) throws Exception {
        Database.connect();

        JFrame window = new JFrame("NotePad");
        window.setSize(650, 450);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());

        // top bar
        JPanel top = new JPanel();
        JButton newBtn = new JButton("New");
        JButton saveBtn = new JButton("Save");
        JButton deleteBtn = new JButton("Delete");
        top.add(new JLabel("Search:"));
        top.add(searchField);
        top.add(newBtn);
        top.add(saveBtn);
        top.add(deleteBtn);
        window.add(top, BorderLayout.NORTH);


        window.add(new JScrollPane(noteList), BorderLayout.WEST);


        JPanel right = new JPanel(new BorderLayout());
        titleField.setFont(new Font("Arial", Font.BOLD, 14));
        bodyArea.setFont(new Font("Arial", Font.PLAIN, 13));
        bodyArea.setLineWrap(true);
        right.add(titleField, BorderLayout.NORTH);
        right.add(new JScrollPane(bodyArea), BorderLayout.CENTER);
        window.add(right, BorderLayout.CENTER);

        window.setVisible(true);
        loadNotes("");


        newBtn.addActionListener(e -> {
            selectedId = -1;
            titleField.setText("");
            bodyArea.setText("");
        });

        saveBtn.addActionListener(e -> {
            try {
                String title = titleField.getText().trim();
                String body = bodyArea.getText().trim();
                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(window, "Title cannot be empty!");
                    return;
                }
                if (selectedId == -1) Database.saveNote(title, body);
                else Database.updateNote(selectedId, title, body);
                loadNotes(searchField.getText());
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        });


        deleteBtn.addActionListener(e -> {
            try {
                if (selectedId == -1) {
                    JOptionPane.showMessageDialog(window, "Select a note first!");
                    return;
                }
                Database.deleteNote(selectedId);
                selectedId = -1;
                titleField.setText("");
                bodyArea.setText("");
                loadNotes(searchField.getText());
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        });


        noteList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && noteList.getSelectedIndex() != -1) {
                String[] note = notes.get(noteList.getSelectedIndex());
                selectedId = Integer.parseInt(note[0]);
                titleField.setText(note[1]);
                bodyArea.setText(note[2]);
            }
        });


        searchField.addActionListener(e -> {
            try { loadNotes(searchField.getText()); }
            catch (Exception ex) { System.out.println(ex.getMessage()); }
        });
    }

    static void loadNotes(String search) throws Exception {
        notes = Database.getNotes(search);
        listModel.clear();
        for (String[] note : notes)
            listModel.addElement(note[1]);
    }
}
