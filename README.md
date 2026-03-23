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
## Run Instructions and Notes

### How to Run the Prototype

The application can be run using IntelliJ or Maven.

Steps:
1. Open the project in IntelliJ  
2. Run the application (`VideoPlayerApplication`)  
3. Access in browser:
   - `http://localhost:8080/play?video=test.mp4` to start a video  
   - `http://localhost:8080/status` to check the system state  

---

### Dependencies

The following are required to run the application:

- Java 17 or higher  
- Maven  
- VLC Media Player installed on the system  

---

### Assumptions and Limitations

- VLC must be installed locally and its path is configured manually in the code  
- Video files must exist in the `videos` folder  
- The application does not provide a graphical user interface (API only)  
- No support for sequential playback of multiple videos  
- Error handling is basic  

---

### Future Improvements

- Add a `/stop` endpoint to manually stop playback  
- Support sequential playback of multiple videos  
- Replace hardcoded paths with configurable settings  
- Improve logging and error handling  
- Optionally add a UI for manual testing  
  
