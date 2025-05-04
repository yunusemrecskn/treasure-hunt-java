import java.util.Scanner;

public class LevelTwoLinkedListGame {
    private LinkedListMap.Node head;
    private String oyuncuAdi;
    private int skor = 0;

    public LevelTwoLinkedListGame(String oyuncuAdi) {
        this.oyuncuAdi = oyuncuAdi;
        LinkedListMap map = new LinkedListMap(30, true);
        head = map.head;
        startGame();
    }

    private void startGame() {
        Scanner scanner = new Scanner(System.in);
        LinkedListMap.Node current = head;
        int adimSayisi = 0;

        System.out.println("💎 2. Seviye Oyun Başladı!\n");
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
                case "İleri2":
                    System.out.println("2 hücre ileri gidiyorsunuz!");
                    current = moveForward(current, 2);
                    break;
                case "Geri2":
                    System.out.println("2 hücre geri gidiyorsunuz!");
                    current = moveBackward(head, current, 2);
                    break;
                case "Boş":
                    System.out.println("Hiçbir şey olmadı.");
                    break;
            }
            System.out.println("Anlık Skor: " + skor);
            System.out.println("-------------------------\n");
        }

        System.out.println("🏁 Oyun Bitti! Toplam Skor: " + skor);
        FileHandler.saveScore(oyuncuAdi, "level2", skor);
    }

    private LinkedListMap.Node moveForward(LinkedListMap.Node node, int steps) {
        for (int i = 0; i < steps && node != null; i++) {
            node = node.next;
        }
        return node;
    }

    private LinkedListMap.Node moveBackward(LinkedListMap.Node head, LinkedListMap.Node current, int steps) {
        LinkedListMap.Node prev = null;
        LinkedListMap.Node temp = head;
        int counter = 0;

        while (temp != null && temp != current) {
            prev = temp;
            temp = temp.next;
            counter++;
        }

        int targetIndex = Math.max(0, counter - steps);
        temp = head;
        for (int i = 0; i < targetIndex; i++) {
            temp = temp.next;
        }
        return temp;
    }
}
