public class Student {
    private int id;
    private String name;
    private String course;
    private int marks;
    private int attendance;

    public Student() {
    }

    public Student(String name, String course, int marks, int attendance) {
        this.name = name;
        this.course = course;
        this.marks = marks;
        this.attendance = attendance;
    }

    public Student(int id, String name, String course, int marks, int attendance) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
        this.attendance = attendance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Course: %s | Marks: %d | Attendance: %d",
                id, name, course, marks, attendance);
    }
}
