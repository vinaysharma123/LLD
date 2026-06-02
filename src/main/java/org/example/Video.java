package org.example;

public class Video {
    int videoId;

    public Video(int videoId, int totalChunks, int totalTimeDuration) {
        this.videoId = videoId;
        this.totalChunks = totalChunks;
        this.totalTimeDuration = totalTimeDuration;
    }

    public int getTotalChunks() {
        return totalChunks;
    }

    public void setTotalChunks(int totalChunks) {
        this.totalChunks = totalChunks;
    }

    public int getTotalTimeDuration() {
        return totalTimeDuration;
    }

    public void setTotalTimeDuration(int totalTimeDuration) {
        this.totalTimeDuration = totalTimeDuration;
    }

    public int getVideoId() {
        return videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    int totalChunks;
    int totalTimeDuration;

}
