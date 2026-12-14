package ex04;

public class DVD extends LibraryItem {

    public DVD(String title, String id) {
        super(title, id);
    }

    @Override
    public int loanDays() {
        return 3;
    }
}