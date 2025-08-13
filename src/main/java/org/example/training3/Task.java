package org.example.training3;

import java.util.UUID;

public class Task {
    private final String id;

    public Task(){
        this.id = UUID.randomUUID().toString();
    }

    public String getId() { return id; }
}
