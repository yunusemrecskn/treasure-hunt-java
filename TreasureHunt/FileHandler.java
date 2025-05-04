// FileHandler.java içeriği buraya gelecek
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE_NAME = "score.txt";

    public static void saveScore(String username, String level, int score) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(username + "," + level + "," + score + "\n");
        } catch (IOException e) {
            System.out.println("Dosyaya yazılamadı: " + e.getMessage());
        }
    }

    public static List<String[]> getUserScores(String username) {
        List<String[]> results = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username)) {
                    results.add(parts);
                }
            }
        } catch (IOException e) {
            System.out.println("Dosya okunamadı: " + e.getMessage());
        }
        return results;
    }
}
