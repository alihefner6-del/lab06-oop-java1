package ex08;

import java.util.Arrays;

public class IntArraySortable implements Sortable {
    private final int[] data;

    public IntArraySortable(int[] data) {
        this.data = data;
    }

    @Override
    public void sort() {
        Arrays.sort(data);
    }

    public void printLine(String label) {
        StringBuilder sb = new StringBuilder(label).append(": ");
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(data[i]);
        }
        System.out.println(sb);
    }
}