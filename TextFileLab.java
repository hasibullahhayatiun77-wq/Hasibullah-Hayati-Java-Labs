import java.io.*;

public class TextFileLab {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("student.txt");
            writer.write("Welcome to Java File Handling!");
            writer.close();

            BufferedReader reader = new BufferedReader(
                new FileReader("student.txt")
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
