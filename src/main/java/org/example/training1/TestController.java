package org.example.training1;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final LongTaskService longTaskService;

    @PostMapping("/start")
    public ResponseEntity<String> start() {
        UUID id = UUID.randomUUID();

        longTaskService.doSmthLong(id);
        return ResponseEntity.ok("Task started with ID: " + id);
    }

}
