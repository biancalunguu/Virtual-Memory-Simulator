package controlLayer;

import simulationCore.algorithms.ReplacementAlgorithm;
import java.util.List;

public class Configuration {

    private int frameCount;
    private int vmSize;
    private int pageSize;
    private ReplacementAlgorithm algorithm;
    private List<Integer> referenceSequence;

    public Configuration(int frameCount, int vmSize, int pageSize, ReplacementAlgorithm algorithm, List<Integer> referenceSequence) {

        if (frameCount <= 0) {
            throw new IllegalArgumentException("Frame count must be positive.");
        }

        if (!isPowerOfTwo(vmSize)) {
            throw new IllegalArgumentException("VM Size must be a power of 2 (e.g., 16, 32, 64). Given: " + vmSize);
        }
        if (!isPowerOfTwo(pageSize)) {
            throw new IllegalArgumentException("Page Size must be a power of 2 (e.g., 4, 8, 16). Given: " + pageSize);
        }

        if (vmSize < pageSize) {
            throw new IllegalArgumentException("VM Size (" + vmSize + ") cannot be smaller than Page Size (" + pageSize + ")");
        }

        if (vmSize % pageSize != 0) {
            throw new IllegalArgumentException("VM Size must be a multiple of Page Size.");
        }

        if (algorithm == null) throw new IllegalArgumentException("Algorithm cannot be null.");
        if (referenceSequence == null || referenceSequence.isEmpty()) throw new IllegalArgumentException("Sequence cannot be empty.");

        this.frameCount = frameCount;
        this.vmSize = vmSize;
        this.pageSize = pageSize;
        this.algorithm = algorithm;
        this.referenceSequence = referenceSequence;
    }

    private boolean isPowerOfTwo(int n) {
        return (n > 0) && ((n & (n - 1)) == 0);
    }

    public int getFrameCount() { return frameCount; }
    public int getVmSize() { return vmSize; }
    public int getPageSize() { return pageSize; }
    public ReplacementAlgorithm getAlgorithm() { return algorithm; }
    public List<Integer> getReferenceSequence() { return referenceSequence; }
}