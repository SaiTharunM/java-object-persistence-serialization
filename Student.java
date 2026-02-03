import java.io.Serializable;

// Student class implementing Serializable
public class Student implements Serializable {

    // Important for version control during serialization
    private static final long serialVersionUID = 1L;

    private int studentId;
    private String name;
    private String email;
    private String course;

    // Sensitive data should not be serialized
    private transient String password;

    // Constructor
    public Student(int studentId, String name, String email, String course, String password) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
        this.password = password;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public String getPassword() {
        return password;
    }

    // Validation method after deserialization
    public boolean isValid() {
        return name != null && email != null && course != null;
    }
}
