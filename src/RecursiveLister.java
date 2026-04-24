import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea textArea;
    private JButton startButton;
    private JButton quitButton;
    private int fileCount;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0x2C3E50));
        titleLabel.setBorder(new EmptyBorder(14, 10, 6, 10));
        add(titleLabel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setBackground(new Color(0xF4F6F7));
        textArea.setForeground(new Color(0x1A252F));
        textArea.setBorder(new EmptyBorder(6, 8, 6, 8));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0xAEB6BF), 1));
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        buttonPanel.setBackground(new Color(0xEAECEE));

        startButton = new JButton("Choose Directory");
        styleButton(startButton, new Color(0x2980B9), Color.WHITE);
        startButton.addActionListener(e -> chooseAndList());

        quitButton = new JButton("Quit");
        styleButton(quitButton, new Color(0xC0392B), Color.WHITE);
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void styleButton(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void chooseAndList() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a Directory to List");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            textArea.setText("");
            fileCount = 0;
            textArea.append("Listing files in: " + selectedDir.getAbsolutePath() + "\n");
            textArea.append("─".repeat(60) + "\n");
            listFiles(selectedDir, 0);
            textArea.append("─".repeat(60) + "\n");
            textArea.append("Total files found: " + fileCount + "\n");
        }
    }

    private void listFiles(File dir, int depth) {
        File[] entries = dir.listFiles();
        if (entries == null) return;

        for (File entry : entries) {
            String indent = "  ".repeat(depth);
            if (entry.isDirectory()) {
                textArea.append(indent + "[DIR]  " + entry.getName() + "\n");
                listFiles(entry, depth + 1);
            } else {
                textArea.append(indent + "       " + entry.getName() + "\n");
                fileCount++;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RecursiveLister::new);
    }
}