import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ListSortable<E extends Comparable & CanPrint>{
    private ArrayList<E> list;

    public ListSortable() {
        list = new ArrayList<>();
    }

    public void add(E sample) {
        list.add(sample);
    }

    public void sort() {
        Collections.sort(list);
    }

    public void print() {
        for (E i : list) {
            i.print();
        }
    }
}
