package controlLayer;

import simulationCore.algorithms.*;
import java.util.List;

public class AlgorithmFactory {

    public static ReplacementAlgorithm create(String name, List<Integer> sequence, int pageSize) {
        return switch (name.toUpperCase()) {
            case "FIFO" -> new FIFOAlgorithm();
            case "LRU" -> new LRUAlgorithm();
            case "CLOCK" -> new ClockAlgorithm();
            case "OPT" -> new OPTAlgorithm(sequence, pageSize);
            default -> throw new IllegalArgumentException("Unknown algorithm: " + name);
        };
    }
}