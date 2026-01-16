package simulationCore.algorithms;

import simulationCore.basics.PhysicalMemory;

public interface ReplacementAlgorithm {
    void onPageAccess(int pageId, PhysicalMemory memory, int currentStep);
    void onPageLoad(int pageId, int frameId, PhysicalMemory memory, int currentStep);
    int selectVictim(PhysicalMemory memory, int currentStep);
}