import javax.management.remote.SubjectDelegationPermission;

public class Student extends Person{
    private String ID;

    public Student() {
        ID = "";
    }

    public Student(String fullname) {
        super(fullname);
        ID = "";
    }

    public Student(String fullname, String email) {
        super(fullname, email);
        ID = "";
    }

    public Student(String fullname, String email, String ID) {
        super(fullname, email);
        this.ID = ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getID() {
        return ID;
    }
}
