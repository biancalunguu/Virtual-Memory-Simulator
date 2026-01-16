package simulationCore.basics;

import java.util.HashMap;
import java.util.Map;

public class PageTable {

    private final Map<Integer, TableEntry> entries = new HashMap<>();
    private final int vmSize;
    private final int pageSize;
    private final int maxPages;

    public PageTable(int vmSize, int pageSize) {
        this.vmSize = vmSize;
        this.pageSize = pageSize;
        this.maxPages = (int) Math.ceil((double) vmSize / pageSize);
    }

    public TableEntry lookupOrCreate(int pageId) {
        if (pageId >= maxPages) {
            throw new IllegalArgumentException("VPN " + pageId + " out of bounds (Max: " + maxPages + ")");
        }
        return entries.computeIfAbsent(pageId, k -> new TableEntry());
    }

    public void invalidate(int pageId) {
        TableEntry e = entries.get(pageId);
        if (e != null) e.setInvalid();
    }

    public int getVpn(int virtualAddress) {
        return virtualAddress / pageSize;
    }

    public int getOffset(int virtualAddress) {
        return virtualAddress % pageSize;
    }

    public Map<Integer, TableEntry> getEntries() {
        return entries;
    }
}