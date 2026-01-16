/*
package controlLayer;

import simulationCore.basics.Frame;
import simulationCore.algorithms.*;

import java.util.Arrays;
import java.util.List;

public class MainOPT {
    public static void main(String[] args) {
        List<Integer> sequence = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 2, 1, 3, 2, 1);
        ReplacementAlgorithm algo = new OPTAlgorithm(sequence); // OPT needs full sequence
        Simulator sim = new Simulator(3, algo); // 3 frames

        System.out.println("Sequence: " + sequence);
        for (int p : sequence) {
            sim.step(p);

            System.out.print("After request " + p + " -> Frames: ");
            for (Frame f : sim.getMemory().getFrames()) {
                System.out.print(f + " ");
            }
            System.out.println();
        }

        System.out.println("Accesses: " + sim.getStatistics().getAccesses());
        System.out.println("Hits: " + sim.getStatistics().getHits());
        System.out.println("Faults: " + sim.getStatistics().getFaults());
        System.out.printf("Fault rate: %.2f%n", sim.getStatistics().getFaultRate());
    }
}
*/
