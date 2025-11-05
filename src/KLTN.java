import java.util.Objects;

public class KLTN<T extends CanPrint,V extends CanPrint> implements Comparable<KLTN>, CanPrint {
    private String name;
    private T student;
    private V mentor;

    public KLTN(String name, T student, V mentor) {
        this.name = name;
        this.student = student;
        this.mentor = mentor;
    }

    public T getStudent() {
        return student;
    }

    public V getMentor() {
        return mentor;
    }

    public String getName() {
        return name;
    }

    public void setMentor(V mentor) {
        this.mentor = mentor;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int compareTo(KLTN o) {
        return name.compareTo(o.getName());
    }

    public void print() {
        System.out.println(name);
    }
}
