package simulationCore.basics;

public class Statistics {
    private int accesses = 0;
    private int faults = 0;
    private int hits = 0;

    public void recordAccess() { accesses++; }
    public void recordFault() { faults++; }
    public void recordHit() { hits++; }

    public int getAccesses() { return accesses; }
    public int getFaults() { return faults; }
    public int getHits() { return hits; }

    public double getFaultRate() {
        return accesses == 0 ? 0.0 : (double) faults / accesses;
    }
}