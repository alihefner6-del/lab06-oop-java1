package ex04;

public class Ex04Demo {
    public static void main(String[] args) {
        LibraryItem book = new Book("Dune", "B001");
        LibraryItem magazine = new Magazine("Nature", "M010");
        LibraryItem dvd = new DVD("Arrival", "D003");

        book.printLoanPolicy();
        magazine.printLoanPolicy();
        dvd.printLoanPolicy();
    }
}