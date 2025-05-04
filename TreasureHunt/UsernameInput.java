
import javax.swing.*;
import java.awt.*;

public class UsernameInput extends JFrame {
    public UsernameInput() {
        setTitle("Oyuncu Adı Girişi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(255, 248, 220));
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JLabel label = new JLabel("Lütfen isminizi girin:", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        add(label);

        JTextField usernameField = new JTextField();
        usernameField.setHorizontalAlignment(JTextField.CENTER);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(usernameField);

        JButton devamButonu = new JButton("🚀 Devam Et");
        devamButonu.setFont(new Font("Arial", Font.BOLD, 16));
        devamButonu.setBackground(new Color(200, 230, 201));
        add(devamButonu);

        devamButonu.addActionListener(e -> {
            String username = usernameField.getText().trim();
            if (!username.isEmpty()) {
                dispose();
                new LevelOneGUI(username);
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen bir isim giriniz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            }
        });

        setVisible(true);
    }
}
