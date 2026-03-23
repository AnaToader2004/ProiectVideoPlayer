package com.winnow.videoplayer.service;

import com.winnow.videoplayer.model.PlayerState;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class VideoService {

    private PlayerState state = PlayerState.IDLE;

    public PlayerState getStatus() {
        return state;
    }

    public String playVideo(String videoName) {

        if (state == PlayerState.PLAYING) {
            return "Already playing a video";
        }

        if (state == PlayerState.FINISHED) {
            state = PlayerState.IDLE;
        }

        File videoFile = new File(
                "C:\\Users\\Ana Toader\\Desktop\\An3Sem2\\video-player\\videos\\" + videoName
        );

        if (!videoFile.exists()) {
            state = PlayerState.ERROR;
            return "Video not found";
        }

        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "D:\\VideoLocal\\VLC\\vlc.exe",
                    "--play-and-exit",
                    videoFile.getAbsolutePath()
            );

            Process process = pb.start();
            state = PlayerState.PLAYING;

            new Thread(() -> {
                try {
                    process.waitFor();
                    state = PlayerState.FINISHED;
                    System.out.println("Video finished");
                } catch (InterruptedException e) {
                    state = PlayerState.ERROR;
                }
            }).start();

            return "Playing " + videoName;

        } catch (IOException e) {
            state = PlayerState.ERROR;
            return "Error playing video";
        }
    }
}