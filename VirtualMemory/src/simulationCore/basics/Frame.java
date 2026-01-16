package simulationCore.basics;

public class Frame {
    private final int id;
    private Page page;
    private int timeStamp;

    public Frame(int id){
        this.id = id;
        this.page = null;
        this.timeStamp = -1;
    }

    public int getId() { return id; }
    public Page getPage() { return page; }
    public int getTimeStamp() { return timeStamp; }

    public void setPage(Page page, int timeStamp) {
        this.page = page;
        this.timeStamp = timeStamp;
    }

    public void clear(){
        this.page = null;
        this.timeStamp = -1;
    }

    public boolean isFree() { return this.page == null; }

    @Override
    public String toString() {
        return isFree() ? "Frame " + id + ": [Empty]" : "Frame " + id + ": [" + this.page + "]";
    }
}