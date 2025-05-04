// BSTNode.java içeriği buraya gelecek
public class BSTNode {
    int score;
    String username;
    String level;
    BSTNode left, right;

    public BSTNode(int score, String username, String level) {
        this.score = score;
        this.username = username;
        this.level = level;
        this.left = null;
        this.right = null;
    }
}
