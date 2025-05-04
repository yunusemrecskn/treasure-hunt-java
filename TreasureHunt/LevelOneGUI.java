
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LevelOneGUI extends JFrame {
    private String oyuncuAdi;

    public LevelOneGUI(String oyuncuAdi) {
        this.oyuncuAdi = oyuncuAdi;
        setTitle("1. Seviye - Hazine Avı");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 248, 255));
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel baslik = new JLabel("🔍 1. Seviye: Hazineyi Bul!", SwingConstants.CENTER);
        baslik.setFont(new Font("Arial", Font.BOLD, 20));
        add(baslik, BorderLayout.NORTH);

        JPanel oyunAlani = new JPanel();
        oyunAlani.setLayout(new GridLayout(4, 4, 5, 5));
        oyunAlani.setBackground(new Color(240, 248, 255));
        add(oyunAlani, BorderLayout.CENTER);

        int hazineKonumu = (int) (Math.random() * 16);

        for (int i = 0; i < 16; i++) {
            JButton btn = new JButton("📦");
            btn.setFont(new Font("Arial", Font.PLAIN, 20));
            int index = i;

            btn.addActionListener(e -> {
                if (index == hazineKonumu) {
                    JOptionPane.showMessageDialog(this, "🎉 Tebrikler " + oyuncuAdi + "! Hazineyi buldun!", "Başarı", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new LevelTwoGUI(oyuncuAdi);
                } else {
                    btn.setEnabled(false);
                    btn.setText("❌");
                }
            });

            oyunAlani.add(btn);
        }

        setVisible(true);
    }
}
