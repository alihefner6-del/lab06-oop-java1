package ex02;

public class Ex02Demo {
    public static void main(String[] args) {
        FileDocument file = new FileDocument();
        file.write("hello");

        ReadOnlyDocument readOnly = new ReadOnlyDocument("syllabus week 6");

        System.out.println("file: " + file.read());
        System.out.println("readonly: " + readOnly.read());
    }
}