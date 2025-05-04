
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class ScoreboardGUI extends JFrame {
    public ScoreboardGUI() {
        setTitle("Skor Tablosu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 255, 240));
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("🏆 Skor Tablosu", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JTextArea skorAlani = new JTextArea();
        skorAlani.setFont(new Font("Monospaced", Font.PLAIN, 16));
        skorAlani.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(skorAlani);
        add(scrollPane, BorderLayout.CENTER);

        JButton geriButonu = new JButton("🔙 Geri Dön");
        geriButonu.setFont(new Font("Arial", Font.PLAIN, 14));
        geriButonu.setBackground(new Color(200, 230, 201));
        add(geriButonu, BorderLayout.SOUTH);

        geriButonu.addActionListener(e -> {
            dispose();
            new MainGUI();
        });

        try (BufferedReader reader = new BufferedReader(new FileReader("score.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                skorAlani.append(line + "\n");
            }
        } catch (IOException e) {
            skorAlani.setText("Skor verisi bulunamadı.");
        }

        setVisible(true);
    }
}
