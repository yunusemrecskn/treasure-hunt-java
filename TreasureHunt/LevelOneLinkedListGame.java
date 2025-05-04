import java.util.Scanner;

public class LevelOneLinkedListGame {
    private LinkedListMap.Node head;
    private String oyuncuAdi;
    private int skor = 0;

    public LevelOneLinkedListGame(String oyuncuAdi) {
        this.oyuncuAdi = oyuncuAdi;
        LinkedListMap map = new LinkedListMap(30, false);
        head = map.head;
        startGame();
    }

    private void startGame() {
        Scanner scanner = new Scanner(System.in);
        LinkedListMap.Node current = head;
        int adimSayisi = 0;

        System.out.println("🎯 1. Seviye Oyun Başladı!\n");
        while (current != null) {
            System.out.println("Zar atmak için ENTER'a bas...");
            scanner.nextLine();
            int zar = (int) (Math.random() * 6) + 1;
            System.out.println("🎲 Zar sonucu: " + zar);

            for (int i = 0; i < zar && current != null; i++) {
                current = current.next;
                adimSayisi++;
            }

            if (current == null) break;

            System.out.println(adimSayisi + ". hücreye geldiniz: " + current.type);
            switch (current.type) {
                case "Hazine":
                    skor += 10;
                    System.out.println("+10 puan kazandınız!");
                    break;
                case "Tuzak":
                    skor -= 5;
                    System.out.println("-5 puan kaybettiniz!");
                    break;
                case "Boş":
                    System.out.println("Hiçbir şey olmadı.");
                    break;
            }
            System.out.println("Anlık Skor: " + skor);
            System.out.println("-------------------------\n");
        }

        System.out.println("🏁 Oyun Bitti! Toplam Skor: " + skor);
        FileHandler.saveScore(oyuncuAdi, "level1", skor);
    }
}
