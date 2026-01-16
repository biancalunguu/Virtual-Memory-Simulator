package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000") // Ensure this matches your Frontend port
public class WebApiController {

    @Autowired
    private SimulationService service;

    @PostMapping("/init")
    public ResponseEntity<?> initialize(@RequestBody Map<String, Object> payload) {
        try {
            String algo = (String) payload.get("algorithm");
            int frames = ((Number) payload.get("frameCount")).intValue();
            int vmSize = ((Number) payload.get("vmSize")).intValue();
            int pageSize = ((Number) payload.get("pageSize")).intValue();
            List<Integer> seq = (List<Integer>) payload.get("sequence");

            service.initialize(algo, frames, vmSize, pageSize, seq);

            return ResponseEntity.ok(service.getController().getSimulationState());

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", e.getMessage()));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", "An unexpected error occurred: " + e.getMessage()));
        }
    }

    @PostMapping("/step")
    public ResponseEntity<Map<String, Object>> step() {
        if (service.getController() == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", "Simulation not initialized"));
        }

        service.step();

        return ResponseEntity.ok(service.getController().getSimulationState());
    }
}