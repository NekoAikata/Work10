public abstract class Person implements CanPrint {
    private String fullname;
    private String email;

    public Person() {
        fullname = "";
        email = "";
    }

    public Person(String fullname) {
        this.fullname = fullname;
        email = "";
    }

    public Person(String fullname, String email) {
        this.fullname = fullname;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public String getFullname() {
        return fullname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public void print() {
        System.out.println(fullname);
    }
}
