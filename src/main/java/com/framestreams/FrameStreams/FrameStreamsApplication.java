package com.framestreams.FrameStreams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FrameStreamsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FrameStreamsApplication.class, args);
        System.out.println("🚀 FrameStreams server started at http://localhost:8080");
    }
}	