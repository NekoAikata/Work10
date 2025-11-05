public class MainProgram {
    public static void main(String[] args) {
        ListSortable<KLTN> kltnListSortable = new ListSortable<>();
        KLTN a = new KLTN<>("a", new Student(), new Teacher());
        KLTN b = new KLTN<>("b", new Student(), new Teacher());
        kltnListSortable.add(a);
        kltnListSortable.add(b);
        kltnListSortable.sort();
        kltnListSortable.print();
    }
}
