package Library;
public class Student extends Member {
    private int grade;
    public Student(int id, String name, int grade) {
        super(id, name, 3);
        this.grade = grade;
    }
    @Override
    public String getType() {
        return "Student";
    }
    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
    public int getGrade() {
        return grade;
    }
}