package simulationCore.algorithms;

import simulationCore.basics.Frame;
import simulationCore.basics.PhysicalMemory;
import java.util.HashMap;
import java.util.Map;

public class LRUAlgorithm implements ReplacementAlgorithm {

    private final Map<Integer, Integer> lastAccess = new HashMap<>();

    @Override
    public void onPageAccess(int pageId, PhysicalMemory memory, int currentStep) {
        int frameId = memory.findFrameContainingPage(pageId);
        if (frameId != -1) {
            lastAccess.put(frameId, currentStep);
        }
    }

    @Override
    public void onPageLoad(int pageId, int frameId, PhysicalMemory memory, int currentStep) {
        lastAccess.put(frameId, currentStep);
    }

    @Override
    public int selectVictim(PhysicalMemory memory, int currentStep) {
        int oldestStep = Integer.MAX_VALUE;
        int victim = -1;

        for (Frame f : memory.getFrames()) {
            if (f != null && !f.isFree()) {
                int t = lastAccess.getOrDefault(f.getId(), -1);
                if (t == -1) return f.getId();

                if (t < oldestStep) {
                    oldestStep = t;
                    victim = f.getId();
                }
            }
        }

        if (victim != -1) {
            lastAccess.remove(victim);
            return victim;
        }
        return 0;
    }
}