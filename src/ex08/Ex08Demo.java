package ex08;

import java.util.List;

public class Ex08Demo {
    public static void main(String[] args) {
        IntArraySortable ints = new IntArraySortable(new int[]{3, 1, 2});
        ints.printLine("ints before");
        ints.sort();
        ints.printLine("ints after");

        StringListSortable strings = new StringListSortable(List.of("pear", "apple", "fig"));
        strings.printLine("strings before");
        strings.sort();
        strings.printLine("strings after");
    }
}