public class Teacher extends Person{
    private String ID;
    private String title;

    public Teacher() {
        ID = "";
        title = "";
    }

    public Teacher(String fullname) {
        super(fullname);
        ID = "";
        title = "";
    }

    public Teacher(String fullname, String email) {
        super(fullname, email);
        ID = "";
        title = "";
    }

    public Teacher(String fullname, String email, String ID) {
        super(fullname, email);
        this.ID = ID;
        title = "";
    }

    public Teacher(String fullname, String email, String ID, String title) {
        super(fullname, email);
        this.ID = ID;
        this.title = title;
    }

    public String getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
