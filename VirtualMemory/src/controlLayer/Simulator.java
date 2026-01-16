package controlLayer;

import simulationCore.algorithms.ReplacementAlgorithm;
import simulationCore.basics.*;

import java.util.List;

public class Simulator {

    private final PageTable pageTable;
    private final PhysicalMemory memory;
    private final ReplacementAlgorithm algorithm;
    private final Statistics stats;

    private int logicalTime = 0;
    private int currentStepIndex = -1;
    private StepResult lastStepResult;

    public Simulator(int frameCount, int vmSize, int pageSize, ReplacementAlgorithm algorithm) {
        this.pageTable = new PageTable(vmSize, pageSize);
        this.memory = new PhysicalMemory(frameCount, pageSize);
        this.algorithm = algorithm;
        this.stats = new Statistics();
    }

    public void run(List<Integer> addressSequence) {
        currentStepIndex = -1;
        for (int addr : addressSequence) {
            step(addr);
        }
    }

    public StepResult step(int virtualAddress) {
        logicalTime++;
        currentStepIndex++;
        stats.recordAccess();

        int vpn = pageTable.getVpn(virtualAddress);
        int offset = pageTable.getOffset(virtualAddress);

        StepResult result = new StepResult(currentStepIndex, virtualAddress, vpn, offset, "");
        TableEntry pte = pageTable.lookupOrCreate(vpn);

        if (pte != null && pte.isValid()) {
            stats.recordHit();
            result.hit = true;
            result.frameId = pte.getFrameId();

            result.physicalAddress = memory.calculatePhysicalAddress(result.frameId, offset);

            result.action = "HIT";
            result.status = String.format("Hit: VPN %d -> Frame %d (PA: %d)", vpn, result.frameId, result.physicalAddress);

            algorithm.onPageAccess(vpn, memory, currentStepIndex);
            pte.setReferenced(true);

            this.lastStepResult = result;
            return result;
        }

        stats.recordFault();
        result.hit = false;

        int frameId = memory.findFreeFrameId();

        if (frameId == -1) {
            frameId = algorithm.selectVictim(memory, currentStepIndex);
            if (frameId < 0) frameId = 0;

            Page evicted = memory.evictFrame(frameId);
            if (evicted != null) {
                pageTable.invalidate(evicted.getId());
                result.action = "FAULT (Evict)";
                result.status = String.format("Fault: Evicted VPN %d from Frame %d", evicted.getId(), frameId);
            }
        } else {
            result.action = "FAULT (Load)";
            result.status = String.format("Fault: Loaded VPN %d into empty Frame %d", vpn, frameId);
        }

        Page page = new Page(vpn);
        memory.loadPageIntoFrame(page, frameId, logicalTime);

        pte.setValid(frameId);
        pte.setReferenced(true);
        pte.setModified(false);

        algorithm.onPageLoad(vpn, frameId, memory, currentStepIndex);

        result.frameId = frameId;
        result.physicalAddress = memory.calculatePhysicalAddress(frameId, offset);

        this.lastStepResult = result;
        return result;
    }

    public PhysicalMemory getMemory() { return memory; }
    public PageTable getPageTable() { return pageTable; }
    public Statistics getStatistics() { return stats; }
}