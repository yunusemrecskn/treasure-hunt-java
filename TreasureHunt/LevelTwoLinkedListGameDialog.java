import javax.swing.*;

public class LevelTwoLinkedListGameDialog extends JFrame {
    public LevelTwoLinkedListGameDialog() {
        String oyuncu = JOptionPane.showInputDialog(this, "Oyuncu adınızı giriniz:");
        if (oyuncu != null && !oyuncu.trim().isEmpty()) {
            new LevelTwoLinkedListGame(oyuncu.trim());
            JOptionPane.showMessageDialog(this, "Seviye 2 bağlantılı liste oyunu konsolda başlatıldı.\nLütfen sonucu terminalde takip edin.");
            new MainGUI();
        } else {
            JOptionPane.showMessageDialog(this, "Geçerli bir oyuncu adı giriniz.");
            new MainGUI();
        }
    }
}
