package Library;
public class Teacher extends Member {
    private String department;
    public Teacher(int id, String name, String department) {
        super(id, name, 5);
        this.department = department;
    }
    @Override
    public String getType() {
        return "Teacher";
    }
    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
    public String getDepartment() {
        return department;
    }
}
