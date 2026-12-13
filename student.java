public class Student {
    private String rollNo;
    private String name;
    private String status;

    public Student(String rollNo, String name, String status) {
        this.rollNo = rollNo;
        this.name = name;
        this.status = status;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
