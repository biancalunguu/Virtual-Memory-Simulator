package simulationCore.basics;

public class TableEntry {
    private boolean valid;
    private int frameId;
    private boolean referenced;
    private boolean modified;

    public TableEntry() {
        this.valid = false;
        this.frameId = -1;
    }

    public int getFrameId() { return frameId; }
    public boolean isValid() { return valid; }
    public boolean isReferenced() { return referenced; }
    public boolean isModified() { return modified; }

    public void setValid(int frameId) {
        this.valid = true;
        this.frameId = frameId;
    }

    public void setInvalid() {
        this.valid = false;
        this.frameId = -1;
        this.referenced = false;
        this.modified = false;
    }

    public void setReferenced(boolean referenced) { this.referenced = referenced; }
    public void setModified(boolean modified) { this.modified = modified; }
}