
import javax.swing.*;
import java.awt.*;

public class MainGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AnaMenu();
        });
    }
}

class AnaMenu extends JFrame {
    public AnaMenu() {
        setTitle("Hazine Avı Macerası");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 245, 255));
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JLabel baslik = new JLabel("<html><span style=\"font-family:Arial;font-size:16pt;font-weight:bold;\">Hazine Avı Macerası</span></html>", SwingConstants.CENTER);
        baslik.setFont(new Font("Arial", Font.BOLD, 20));
        add(baslik);

        JButton baslatButonu = new JButton("🎮 Oyunu Başlat");
        JButton skorButonu = new JButton("📊 Skor Tablosu");

        baslatButonu.setFont(new Font("Arial", Font.PLAIN, 16));
        skorButonu.setFont(new Font("Arial", Font.PLAIN, 16));

        baslatButonu.setBackground(new Color(200, 230, 201));
        skorButonu.setBackground(new Color(255, 224, 178));

        add(baslatButonu);
        add(skorButonu);

        baslatButonu.addActionListener(e -> {
            dispose();
            new UsernameInput();
        });

        skorButonu.addActionListener(e -> {
            dispose();
            new ScoreboardGUI();
        });

        setVisible(true);
    }
}
