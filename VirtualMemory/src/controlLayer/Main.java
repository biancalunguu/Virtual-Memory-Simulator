/*
package controlLayer;

import simulationCore.basics.Frame;
import simulationCore.basics.Statistics;
import simulationCore.algorithms.ReplacementAlgorithm;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int frames = 5;
        System.out.println("\n");

        System.out.println("Choose algorithm:");
        System.out.println("1. FIFO");
        System.out.println("2. LRU");
        System.out.println("3. OPT");
        System.out.println("4. CLOCK");
        System.out.print("Enter choice: ");
        int algoChoice = 4;
        System.out.println("\n");

        String algoName = switch (algoChoice) {
            case 1 -> "FIFO";
            case 2 -> "LRU";
            case 3 -> "OPT";
            case 4 -> "CLOCK";
            default -> "FIFO";
        };

        System.out.println("1. Enter custom sequence");
        System.out.println("2. Generate random sequence");
        System.out.print("Option: ");
        int seqChoice = 2;
        System.out.println("\n");

        List<Integer> sequence;

        if (seqChoice == 1) {
            System.out.print("Enter sequence (numbers separated by spaces): ");
            scanner.nextLine();  // clear
            String line = scanner.nextLine();
            sequence = new ArrayList<>();
            for (String s : line.split(" ")) {
                sequence.add(Integer.parseInt(s));
            }
        } else {
            System.out.print("Length of sequence: ");
            int len = scanner.nextInt();
            System.out.print("Maximum page number: ");
            int maxPage = scanner.nextInt();
            sequence = SequenceGenerator.generateRandomSequence(len, maxPage);
            System.out.println("Generated: " + sequence);
        }

        ReplacementAlgorithm algorithm =
                AlgorithmFactory.create(algoName, sequence);

        Configuration config =
                new Configuration(frames, algorithm, sequence);

        SimulationController controller =
                new SimulationController(config);

        System.out.println("\n--- Simulation Started ---");
        System.out.println("Sequence: " + sequence);
        System.out.println("Algorithm: " + algoName);
        System.out.println("Frames: " + frames);

        while (true) {
            System.out.println("\n1. Step");
            System.out.println("2. Run all");
            System.out.println("3. Reset");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int c = 2;
            System.out.println("\n");

            if (c == 1) {
                if (controller.isFinished()) {
                    System.out.println("Simulation finished.");
                    continue;
                }
                controller.step();
                printMemory(controller);

            } else if (c == 2) {
                controller.runAll();
                printMemory(controller);
                printStats(controller);

            } else if (c == 3) {
                controller.reset();
                System.out.println("Simulation reset.");
            }

            else if (c == 4) break;
            break;

        }
    }

    private static void printMemory(SimulationController c) {
        System.out.print("Frames: ");
        for (Frame f : c.getSimulator().getMemory().getFrames()) {
            System.out.print(f + " ");
        }
        System.out.println();
    }

    private static void printStats(SimulationController c) {
        Statistics s = c.getSimulator().getStatistics();
        System.out.println("Accesses: " + s.getAccesses());
        System.out.println("Hits: " + s.getHits());
        System.out.println("Faults: " + s.getFaults());
        System.out.printf("Fault rate: %.2f%n", s.getFaultRate());
    }
}
*/
