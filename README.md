## Overview

I built a simple Spring Boot application that allows control of video playback through an HTTP API. The goal of this application is to simulate video scenarios for testing a computer vision system, replacing the need for physical objects.

---

## How It Works

The application allows starting a specific video using an HTTP request. If a video is already playing, the system prevents starting another one and returns an appropriate message.

When the video finishes, the media player automatically closes, and the system state is updated to `FINISHED`, allowing a new video to be played without issues.

The application also provides the ability to check the current system state, which can be:

- `IDLE` – no video is playing  
- `PLAYING` – a video is currently running  
- `FINISHED` – the video has completed  
- `ERROR` – an error occurred  

---

## API

The application exposes two main endpoints:

- `GET /play?video=<video_name>`  
  → starts playback of the specified video  

- `GET /status`  
  → returns the current system state (`IDLE`, `PLAYING`, `FINISHED`, or `ERROR`)  

---

## Support for Automated Testing

This application allows automated tests to control video playback in a simple and repeatable way.

Tests can send requests to trigger specific video scenarios and can check the system status to determine whether a video is currently playing or has finished.

Additionally, the application prevents multiple videos from running at the same time, ensuring stable and predictable behavior during testing.

---

## Limitations

- The application depends on VLC being installed on the system  
- Paths to VLC and video files are hardcoded  
- No graphical user interface (UI) is provided  
- No support for sequential playback of multiple videos  
- Error handling is limited  

---

## Future Improvements

- Add a `/stop` endpoint to manually stop playback  
- Support sequential playback of multiple videos  
- Make file paths configurable instead of hardcoded  
- Improve error handling and logging
  
