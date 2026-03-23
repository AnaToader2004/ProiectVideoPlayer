package com.winnow.videoplayer.controller;

import com.winnow.videoplayer.model.PlayerState;
import com.winnow.videoplayer.service.VideoService;
import org.springframework.web.bind.annotation.*;

@RestController
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping("/play")
    public String play(@RequestParam String video) {
        return videoService.playVideo(video);
    }

    @GetMapping("/status")
    public PlayerState status() {
        return videoService.getStatus();
    }
}