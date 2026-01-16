package simulationCore.algorithms;

import simulationCore.basics.Frame;
import simulationCore.basics.PhysicalMemory;
import java.util.ArrayDeque;
import java.util.Deque;

public class FIFOAlgorithm implements ReplacementAlgorithm {

    private final Deque<Integer> queue;

    public FIFOAlgorithm() {
        this.queue = new ArrayDeque<>();
    }

    @Override
    public void onPageAccess(int pageId, PhysicalMemory memory, int currentStep) {
    }

    @Override
    public void onPageLoad(int pageId, int frameId, PhysicalMemory memory, int currentStep) {
        queue.addLast(frameId);
    }

    @Override
    public int selectVictim(PhysicalMemory memory, int currentStep) {
        while (!queue.isEmpty()) {
            int candidate = queue.pollFirst();
            Frame f = memory.getFrame(candidate);
            if (f != null && !f.isFree()) {
                return candidate;
            }
        }
        for (Frame f : memory.getFrames()) {
            if (!f.isFree()) return f.getId();
        }
        return 0;
    }
}