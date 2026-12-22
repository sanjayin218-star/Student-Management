public class Student {
    private int id;
    private String name;
    private String course;
    private String grade;

    public Student(int id, String name, String course, String grade) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String toFileString() {
        return id + "," + name + "," + course + "," + grade;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Course: " + course +
               " | Grade: " + grade;
    }
}
