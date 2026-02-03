import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializeStudent {

    public static void main(String[] args) {

        // Deserialization process
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("student.ser"))) {

            Student student = (Student) ois.readObject();

            // Validate object after restoration
            if (student.isValid()) {

                System.out.println(" Student object deserialized successfully!\n");

                System.out.println("Student ID : " + student.getStudentId());
                System.out.println("Name       : " + student.getName());
                System.out.println("Email      : " + student.getEmail());
                System.out.println("Course     : " + student.getCourse());
                System.out.println("Password   : " + student.getPassword()); // Will be null
            }
            else {
                System.out.println("❌ Invalid student data after deserialization.");
            }

        }
        catch (IOException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
        catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }
    }
}
