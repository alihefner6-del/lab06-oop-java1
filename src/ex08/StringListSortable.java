package ex08;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringListSortable implements Sortable {
    private final List<String> items;

    public StringListSortable(List<String> items) {
        this.items = new ArrayList<>(items);
    }

    @Override
    public void sort() {
        Collections.sort(items);
    }

    public void printLine(String label) {
        System.out.println(label + ": " + String.join(" ", items));
    }
}