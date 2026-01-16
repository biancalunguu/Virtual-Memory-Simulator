package controlLayer;

public class StepResult {
    public int stepId;
    public int virtualAddress;
    public int vpn;
    public int offset;
    public int frameId;
    public int physicalAddress;
    public boolean hit;
    public String action;
    public String status;

    public StepResult(int stepId, int va, int vpn, int offset, String status) {
        this.stepId = stepId;
        this.virtualAddress = va;
        this.vpn = vpn;
        this.offset = offset;
        this.status = status;
        this.frameId = -1;
        this.physicalAddress = -1;
    }
}