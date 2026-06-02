package org.example;

public class ProgressUpdateDetails {
    public ProgressUpdateDetails(int userId, Boolean completedStatus, int timeWatched, int videoId) {
        this.userId = userId;
        this.completedStatus = completedStatus;
        this.timeWatched = timeWatched;
        VideoId = videoId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getVideoId() {
        return VideoId;
    }

    public void setVideoId(int videoId) {
        VideoId = videoId;
    }

    public int getTimeWatched() {
        return timeWatched;
    }

    public void setTimeWatched(int timeWatched) {
        this.timeWatched = timeWatched;
    }

    public Boolean getCompletedStatus() {
        return completedStatus;
    }

    public void setCompletedStatus(Boolean completedStatus) {
        this.completedStatus = completedStatus;
    }

    int userId;
    int VideoId;
    int timeWatched;
    Boolean completedStatus;

}
