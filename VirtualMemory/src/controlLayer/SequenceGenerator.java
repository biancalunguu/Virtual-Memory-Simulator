package controlLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SequenceGenerator {

    public static List<Integer> generateRandomSequence(int length, int vmSize) {
        if (length <= 0) throw new IllegalArgumentException("Length must be positive");

        Random r = new Random();
        List<Integer> seq = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            seq.add(r.nextInt(vmSize));
        }
        return seq;
    }


    public static List<Integer> generateLocalitySequence(int length, int vmSize) {
        if (length <= 0) throw new IllegalArgumentException("Length must be positive");

        Random r = new Random();
        List<Integer> seq = new ArrayList<>();

        int currentAddr = r.nextInt(vmSize);

        for (int i = 0; i < length; i++) {
            seq.add(currentAddr);

            if (r.nextDouble() < 0.8) {
                int offsetChange = r.nextInt(101) - 50;
                currentAddr += offsetChange;

                if (currentAddr < 0) currentAddr = 0;
                if (currentAddr >= vmSize) currentAddr = vmSize - 1;
            } else {
                currentAddr = r.nextInt(vmSize);
            }
        }
        return seq;
    }
}