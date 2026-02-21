package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class DaemonService {

    private boolean running = false;

    public String start() {
        running = true;
        return "Daemon started";
    }

    public String stop() {
        running = false;
        return "Daemon stopped";
    }

    public String getStatus() {
        return running ? "RUNNING" : "STOPPED";
    }
}
