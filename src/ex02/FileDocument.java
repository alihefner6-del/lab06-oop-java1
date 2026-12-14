package ex02;

public class FileDocument implements Readable, Writable {
    private String content = "";

    @Override
    public String read() {
        return content;
    }

    @Override
    public void write(String text) {
        this.content = text;
    }
}