// BSTree.java içeriği buraya gelecek
import java.util.*;

public class BSTree {
    BSTNode root;

    public void insert(int score, String username, String level) {
        root = insertRec(root, score, username, level);
    }

    private BSTNode insertRec(BSTNode root, int score, String username, String level) {
        if (root == null) {
            return new BSTNode(score, username, level);
        }
        if (score < root.score) {
            root.left = insertRec(root.left, score, username, level);
        } else {
            root.right = insertRec(root.right, score, username, level);
        }
        return root;
    }

    public List<String> inorder() {
        List<String> result = new ArrayList<>();
        inorderRec(root, result);
        return result;
    }

    private void inorderRec(BSTNode node, List<String> result) {
        if (node != null) {
            inorderRec(node.left, result);
            result.add(node.score + " (" + node.level + ")");
            inorderRec(node.right, result);
        }
    }

    public String getMin() {
        if (root == null) return "N/A";
        BSTNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.score + " (" + current.level + ")";
    }

    public String getMax() {
        if (root == null) return "N/A";
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.score + " (" + current.level + ")";
    }
}
