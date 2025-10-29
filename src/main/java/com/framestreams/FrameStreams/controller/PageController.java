package com.framestreams.FrameStreams.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String homePage() {
        return "index.html";
    }

    @GetMapping("/upload")
    public String uploadPage() {
        return "upload.html";
    }

    @GetMapping("/video")
    public String videoPage() {
        return "video.html";
    }

    @GetMapping("/user")
    public String userPage() {
        return "user.html";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register.html";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "admin.html";
    }

    @GetMapping("/lib")
    public String libraryPage() {
        return "lib.html";
    }
}
