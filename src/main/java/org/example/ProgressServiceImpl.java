package org.example;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ProgressServiceImpl {
    Map<String,ProgressUpdateDetails> mp;
    public ProgressServiceImpl() {
        mp= new HashMap<>();
    }
    String getKey(int userid, int videoId) {
        return String.valueOf(userid)+String.valueOf(videoId);
    }

    public ProgressUpdateDetails getprogress(int userId, int videoId){
        return mp.get(getKey(userId,videoId));
    }
    public ProgressUpdateDetails saveProgress(int userId, int videoId, int second){

        if(!mp.containsKey(getKey(userId,videoId))){
            mp.put(getKey(userId,videoId),new ProgressUpdateDetails(userId,false,0,videoId));
        }
        ProgressUpdateDetails pr=mp.get(getKey(userId,videoId));
        // search the video Id and get video detail;
        Video v= new Video(101,20,120);
        if(second>v.totalTimeDuration) return null;
        int time=Math.max(0,Math.min(second,v.totalTimeDuration));
        if(time>= (v.getTotalChunks()-1)*(v.getTotalTimeDuration()/v.getTotalChunks())){
            pr.setCompletedStatus(true);
        }
        else {
            pr.setTimeWatched(time);
        }
        return pr;

    }
}
