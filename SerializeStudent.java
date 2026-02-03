import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeStudent {

    public static void main(String[] args) {

        // Creating student object
        Student student = new Student(
                101,
                "Sai Tharun",
                "saitharun6473@gmail.com",
                "Computer Science",
                "MySecretPassword"
        );

        // Serialization process
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("student.ser"))) {

            oos.writeObject(student);
            System.out.println(" Student object serialized successfully!");
        }
        catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
    }
}
