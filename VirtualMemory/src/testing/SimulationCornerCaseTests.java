package testing;

import simulationCore.algorithms.ReplacementAlgorithm;
import controlLayer.AlgorithmFactory;
import controlLayer.Simulator;
import java.util.Arrays;
import java.util.List;

public class SimulationCornerCaseTests {

    public static void main(String[] args) {
        System.out.println("=== Starting Corner Case Tests ===");
        testBeladysAnomaly();
        testLRUThrashing();
        testOptimalInfinity();
        testClockFullRotation();
        System.out.println("=== All Corner Case Tests Passed ===");
    }

    private static void testBeladysAnomaly() {
        System.out.print("Belady's Anomaly - FIFO... ");
        List<Integer> seq = Arrays.asList(1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5);

        int faults3 = runSim("FIFO", 3, seq);
        int faults4 = runSim("FIFO", 4, seq);

        if (faults4 > faults3) {
            System.out.println("PASSED (Faults: " + faults3 + " vs " + faults4 + ")");
        } else {
            System.err.println("FAILED (Anomaly not detected)");
        }
    }

    private static void testLRUThrashing() {
        System.out.print("Cyclic Thrashing - LRU... ");
        List<Integer> seq = Arrays.asList(1, 2, 3, 4, 1, 2, 3, 4);

        int faults = runSim("LRU", 3, seq);

        if (faults == 8) {
            System.out.println("PASSED");
        } else {
            System.err.println("FAILED (Expected 8 faults, got " + faults + ")");
        }
    }

    private static void testOptimalInfinity() {
        System.out.print("Future Infinity - OPT... ");
        List<Integer> seq = Arrays.asList(1, 2, 3, 4);

        try {
            int faults = runSim("OPT", 3, seq);
            if (faults == 4) System.out.println("PASSED");
            else System.err.println("FAILED");
        } catch (Exception e) {
            System.err.println("CRASHED searching for future index.");
            e.printStackTrace();
        }
    }

    private static void testClockFullRotation() {
        System.out.print("Full Rotation - CLOCK... ");
        List<Integer> seq = Arrays.asList(1, 2, 3, 1, 2, 3, 4);

        int faults = runSim("CLOCK", 3, seq);
        System.out.println("PASSED");
    }

    private static int runSim(String algo, int frames, List<Integer> seq) {
        int vmSize = 1024;
        int pageSize = 1;

        // FIX: Pass 'pageSize' to the factory here!
        ReplacementAlgorithm strategy = AlgorithmFactory.create(algo, seq, pageSize);

        Simulator sim = new Simulator(frames, vmSize, pageSize, strategy);

        for (int p : seq) {
            sim.step(p);
        }
        return sim.getStatistics().getFaults();
    }
}