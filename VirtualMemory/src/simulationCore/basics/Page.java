package simulationCore.basics;

public class Page {
    private int id;
    private String data;

    public Page(int id) {
        this.id = id;
        this.data = "Page " + id;
    }

    public int getId() { return id; }

    @Override
    public String toString() { return "Page:" + id; }
}