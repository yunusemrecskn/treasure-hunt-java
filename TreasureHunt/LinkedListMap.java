public class LinkedListMap {
    public static class Node {
        String type; // "Hazine", "Tuzak", "Boş", "İleri2", "Geri2"
        Node next;

        public Node(String type) {
            this.type = type;
            this.next = null;
        }
    }

    public Node head;

    public LinkedListMap(int size, boolean isLevelTwo) {
        head = null;
        Node current = null;
        for (int i = 0; i < size; i++) {
            String type = generateRandomType(isLevelTwo);
            Node newNode = new Node(type);
            if (head == null) {
                head = newNode;
                current = head;
            } else {
                current.next = newNode;
                current = current.next;
            }
        }
    }

    private String generateRandomType(boolean isLevelTwo) {
        int r = (int)(Math.random() * 10);
        if (r < 3) return "Tuzak";
        else if (r < 6) return "Hazine";
        else if (isLevelTwo && r == 6) return "İleri2";
        else if (isLevelTwo && r == 7) return "Geri2";
        else return "Boş";
    }

    public void printMap() {
        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". Hücre: " + current.type);
            index++;
            current = current.next;
        }
    }
}
