package simulationCore.algorithms;

import simulationCore.basics.Frame;
import simulationCore.basics.PhysicalMemory;
import java.util.HashMap;
import java.util.Map;

public class ClockAlgorithm implements ReplacementAlgorithm {

    private final Map<Integer, Boolean> referenced = new HashMap<>();
    private int clockHand = 0;

    @Override
    public void onPageAccess(int pageId, PhysicalMemory memory, int currentStep) {
        int frameId = memory.findFrameContainingPage(pageId);
        if (frameId != -1) {
            referenced.put(frameId, true);
        }
    }

    @Override
    public void onPageLoad(int pageId, int frameId, PhysicalMemory memory, int currentStep) {
        referenced.put(frameId, true);
        if (clockHand >= memory.getFrameCount()) {
            clockHand = 0;
        }
    }

    @Override
    public int selectVictim(PhysicalMemory memory, int currentStep) {
        int frameCount = memory.getFrameCount();
        if (frameCount == 0) return -1;

        while (true) {
            clockHand = clockHand % frameCount;
            Frame f = memory.getFrame(clockHand);

            if (f == null || f.isFree()) {
                clockHand++;
                continue;
            }

            boolean ref = referenced.getOrDefault(clockHand, false);
            if (!ref) {
                int victim = clockHand;
                clockHand++;
                referenced.remove(victim);
                return victim;
            }

            referenced.put(clockHand, false);
            clockHand++;
        }
    }
}