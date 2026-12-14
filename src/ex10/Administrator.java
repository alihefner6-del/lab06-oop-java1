package ex10;

public class Administrator extends User {
    private final String office;

    public Administrator(String name, String office) {
        super(name);
        this.office = office;
    }

    public String getOffice() {
        return office;
    }

    @Override
    public String role() {
        return "Administrator";
    }
}