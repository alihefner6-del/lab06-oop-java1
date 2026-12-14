package ex04;

public class Book extends LibraryItem {

    public Book(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 21;
    }
}