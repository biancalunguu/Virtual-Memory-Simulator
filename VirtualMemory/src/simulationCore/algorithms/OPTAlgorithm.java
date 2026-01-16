package simulationCore.algorithms;

import simulationCore.basics.Frame;
import simulationCore.basics.PhysicalMemory;
import java.util.List;

public class OPTAlgorithm implements ReplacementAlgorithm {

    private final List<Integer> referenceSequence;
    private final int pageSize;

    public OPTAlgorithm(List<Integer> referenceSequence, int pageSize) {
        this.referenceSequence = referenceSequence;
        this.pageSize = pageSize;
    }

    @Override
    public void onPageAccess(int pageId, PhysicalMemory memory, int currentStep) { }

    @Override
    public void onPageLoad(int pageId, int frameId, PhysicalMemory memory, int currentStep) { }

    @Override
    public int selectVictim(PhysicalMemory memory, int currentStep) {
        int victim = -1;
        int farthest = -1;

        for (Frame frame : memory.getFrames()) {
            if (frame == null || frame.isFree()) continue;

            int pageId = frame.getPage().getId();
            int nextUse = findNextUse(pageId, currentStep);

            if (nextUse == -1) {
                return frame.getId();
            }

            if (nextUse > farthest) {
                farthest = nextUse;
                victim = frame.getId();
            }
        }
        return (victim != -1) ? victim : 0;
    }

    private int findNextUse(int pageId, int currentStep) {
        for (int i = currentStep + 1; i < referenceSequence.size(); i++) {
            int futureVpn = referenceSequence.get(i) / pageSize;

            if (futureVpn == pageId) return i;
        }
        return -1;
    }
}