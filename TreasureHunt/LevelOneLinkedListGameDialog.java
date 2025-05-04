import javax.swing.*;

public class LevelOneLinkedListGameDialog extends JFrame {
    public LevelOneLinkedListGameDialog() {
        String oyuncu = JOptionPane.showInputDialog(this, "Oyuncu adınızı giriniz:");
        if (oyuncu != null && !oyuncu.trim().isEmpty()) {
            new LevelOneLinkedListGame(oyuncu.trim());
            JOptionPane.showMessageDialog(this, "Seviye 1 bağlantılı liste oyunu konsolda başlatıldı.\nLütfen sonucu terminalde takip edin.");
            new MainGUI();
        } else {
            JOptionPane.showMessageDialog(this, "Geçerli bir oyuncu adı giriniz.");
            new MainGUI();
        }
    }
}
