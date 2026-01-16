package controlLayer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimulationController {

    private Configuration config;
    private Simulator simulator;
    private List<Integer> sequence;
    private int currentIndex = 0;
    private StepResult lastStepResult;

    public SimulationController(Configuration config) {
        this.config = config;
        initializeSimulation();
    }

    private void initializeSimulation() {
        this.simulator = new Simulator(
                config.getFrameCount(),
                config.getVmSize(),
                config.getPageSize(),
                config.getAlgorithm()
        );
        this.sequence = config.getReferenceSequence();
        this.currentIndex = 0;
    }

    public void step() {
        if (currentIndex >= sequence.size()) {
            return;
        }

        int address = sequence.get(currentIndex);

        this.lastStepResult = simulator.step(address);

        currentIndex++;
    }

    public Map<String, Object> getSimulationState() {
        Map<String, Object> response = new HashMap<>();

        if (lastStepResult != null) {
            response.put("stepResult", lastStepResult);
        }

        response.put("memory", simulator.getMemory().getFrames());
        response.put("pageTable", simulator.getPageTable().getEntries());
        response.put("stats", simulator.getStatistics());

        response.put("currentIndex", currentIndex);
        response.put("finished", currentIndex >= sequence.size());

        return response;
    }

    public StepResult getLastStepResult() {
        return this.lastStepResult;
    }

    public Simulator getSimulator() {
        return simulator;
    }
}