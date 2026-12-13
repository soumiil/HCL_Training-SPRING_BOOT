package in.jecrcfoundation;

public class Student {
    private String name;
    private String department;
    private String college;

    public Student() {}

    public Student(String name, String department, String college) {
        this.name = name;
        this.department = department;
        this.college = college;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }
}
