public class Student {

    private int id;
    private String name;
    private int score;

    // Constructor
    public Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    // Convert student information into a string
    public String toString() {
        return id + "," + name + "," + score;
    }
}
