
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class LevelTwoGUI extends JFrame {
    private String oyuncuAdi;

    public LevelTwoGUI(String oyuncuAdi) {
        this.oyuncuAdi = oyuncuAdi;
        setTitle("2. Seviye - Son Hazine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 245, 238));
        setSize(600, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel baslik = new JLabel("💎 2. Seviye: Son Hazineyi Bul!", SwingConstants.CENTER);
        baslik.setFont(new Font("Arial", Font.BOLD, 20));
        add(baslik, BorderLayout.NORTH);

        JPanel oyunAlani = new JPanel();
        oyunAlani.setLayout(new GridLayout(5, 5, 5, 5));
        oyunAlani.setBackground(new Color(255, 245, 238));
        add(oyunAlani, BorderLayout.CENTER);

        int hazineKonumu = (int) (Math.random() * 25);

        for (int i = 0; i < 25; i++) {
            JButton btn = new JButton("🪙");
            btn.setFont(new Font("Arial", Font.PLAIN, 20));
            int index = i;

            btn.addActionListener(e -> {
                if (index == hazineKonumu) {
                    JOptionPane.showMessageDialog(this, "🎉 Tebrikler " + oyuncuAdi + "! Son hazineyi de buldun!", "Oyun Bitti", JOptionPane.INFORMATION_MESSAGE);
                    puanKaydet(oyuncuAdi);
                    dispose();
                    new ScoreboardGUI();
                } else {
                    btn.setEnabled(false);
                    btn.setText("❌");
                }
            });

            oyunAlani.add(btn);
        }

        setVisible(true);
    }

    private void puanKaydet(String oyuncuAdi) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("score.txt", true))) {
            writer.write(oyuncuAdi + " - Tamamladı\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
