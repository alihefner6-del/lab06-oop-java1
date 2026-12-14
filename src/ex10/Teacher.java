package ex10;

public class Teacher extends User {
    private final String department;

    public Teacher(String name, String department) {
        super(name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String role() {
        return "Teacher";
    }
}