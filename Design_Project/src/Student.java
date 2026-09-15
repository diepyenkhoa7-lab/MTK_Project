
public class Student {
    // Thuộc tính
    private String name;
    private int age;
    private String studentID;

    // Constructorz
    public Student(String name, int age, String studentID) {
        this.name = name;
        this.age = age;
        this.studentID = studentID;
    }
// Getter & Setter cho Name
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Getter & Setter cho Age
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // Getter & Setter cho StudentID
    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }
}
