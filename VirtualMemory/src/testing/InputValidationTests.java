package testing;

import controlLayer.Configuration;
import controlLayer.SimulationController;
import org.junit.Test;
import org.junit.Assert;
import simulationCore.algorithms.FIFOAlgorithm;

import java.util.List;

public class InputValidationTests {

    private static final int DEFAULT_VM_SIZE = 64;
    private static final int DEFAULT_PAGE_SIZE = 16;
    private static final int DEFAULT_FRAMES = 3;

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeFrames() {
        new Configuration(-4, DEFAULT_VM_SIZE, DEFAULT_PAGE_SIZE, new FIFOAlgorithm(), List.of(1, 2, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptySequence() {
        new Configuration(DEFAULT_FRAMES, DEFAULT_VM_SIZE, DEFAULT_PAGE_SIZE, new FIFOAlgorithm(), List.of());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullAlgorithm() {
        new Configuration(DEFAULT_FRAMES, DEFAULT_VM_SIZE, DEFAULT_PAGE_SIZE, null, List.of(1, 2, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativePageId() {
        new Configuration(DEFAULT_FRAMES, DEFAULT_VM_SIZE, DEFAULT_PAGE_SIZE, new FIFOAlgorithm(), List.of(1, -5, 3));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVmSizeSmallerThanPageSize() {
        new Configuration(DEFAULT_FRAMES, 10, 16, new FIFOAlgorithm(), List.of(1, 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativePageSize() {
        new Configuration(DEFAULT_FRAMES, 64, -16, new FIFOAlgorithm(), List.of(1, 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddressOutOfBounds() {
        new Configuration(DEFAULT_FRAMES, 64, 16, new FIFOAlgorithm(), List.of(1, 100));
    }

    @Test
    public void testValidConfiguration() {
        Configuration c = new Configuration(3, DEFAULT_VM_SIZE, DEFAULT_PAGE_SIZE, new FIFOAlgorithm(), List.of(1, 2, 3));
        SimulationController sc = new SimulationController(c);

        Assert.assertNotNull("Simulator should be initialized", sc.getSimulator());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNonPowerOfTwoPageSize() {
        new Configuration(3, 64, 17, new FIFOAlgorithm(), List.of(1, 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNonPowerOfTwoVmSize() {
        new Configuration(3, 65, 16, new FIFOAlgorithm(), List.of(1, 2));
    }
}