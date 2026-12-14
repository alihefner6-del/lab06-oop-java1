package ex04;

public class Magazine extends LibraryItem {

    public Magazine(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 7;
    }
}