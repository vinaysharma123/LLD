package org.example;


public class SessionDetail {
    String Session_Id;
    int videoId;

    public int getResumefrom() {
        return resumefrom;
    }

    public void setResumefrom(int resumefrom) {
        this.resumefrom = resumefrom;
    }

    int resumefrom;
    public SessionDetail(String session_Id, String mediumType, Boolean status, int user_id, int videoId) {
        Session_Id = session_Id;
        this.mediumType = mediumType;
        this.status = status;
        this.user_id = user_id;
        this.videoId = videoId;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    int user_id;
    Boolean status;
    String mediumType;

    public String getSession_Id() {
        return Session_Id;
    }

    public void setSession_Id(String session_Id) {
        Session_Id = session_Id;
    }

    public int getVideoId() {
        return videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getMediumType() {
        return mediumType;
    }

    public void setMediumType(String mediumType) {
        this.mediumType = mediumType;
    }


}
