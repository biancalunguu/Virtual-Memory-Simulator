package service;

import org.springframework.stereotype.Service;
import simulationCore.algorithms.ReplacementAlgorithm;
import controlLayer.AlgorithmFactory;
import controlLayer.Configuration;
import controlLayer.SimulationController;

import java.util.List;

@Service
public class SimulationService {

    private SimulationController controller;

    public void initialize(String algoName, int frames, int vmSize, int pageSize, List<Integer> sequence) {

        ReplacementAlgorithm algo = AlgorithmFactory.create(
                algoName,
                sequence,
                pageSize
        );

        Configuration config = new Configuration(frames, vmSize, pageSize, algo, sequence);

        this.controller = new SimulationController(config);
    }

    public SimulationController getController() {
        return this.controller;
    }

    public void step() {
        if (controller != null) {
            controller.step();
        }
    }
}