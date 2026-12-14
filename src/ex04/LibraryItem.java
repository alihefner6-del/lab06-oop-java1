package ex04;

public abstract class LibraryItem {
    private final String title;
    private final String id;

    public LibraryItem(String title, String id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public abstract int loanDays();

    public void printLoanPolicy() {
        System.out.println(title + " (" + id + "): " + loanDays() + " days");
    }
}