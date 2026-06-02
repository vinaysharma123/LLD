package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/*
  *   POST   /api/v1/sessions                           → start session
 *   GET    /api/v1/sessions/{sessionId}               → session detail
 *   PATCH  /api/v1/sessions/{sessionId}/progress      → heartbeat update
 *   POST   /api/v1/sessions/{sessionId}/end           → end session
 *
  *   GET    /api/v1/videos                             → catalog
 *   GET    /api/v1/videos/{videoId}/chunks/{index}    → fetch chunk
 *
*   GET    /api/v1/users/{userId}/progress/{videoId}  → saved bookmark
 *
  * Using POST for "end" (not DELETE) because ending a session is a state
 * transition with a request body (finalPosition), not a resource deletion.
        */

@RestController
@RequestMapping("/api/v1")
public class SessionController {
@Autowired
    SessionService sessionService;
@Autowired
ProgressServiceImpl progressImpl;


/*  POST   /api/v1/sessions*/
@PostMapping("/api/v1/sessions")
    SessionDetail startSession(@RequestBody StartSessionRequest req) {
            SessionDetail s=sessionService.getSession(req.user_Id,req.videoId);
            if(s!=null){
                return s;
            }
    String sessionId = UUID.randomUUID().toString();
            SessionDetail ns= new SessionDetail(sessionId,"mobile",false,req.user_Id,req.user_Id);
        sessionService.save(sessionId,s);
        return  s;

   }
   @GetMapping("/api/v1/sessions/{sessionId} ")
    public SessionDetail getSession(@PathVariable String id){
            return sessionService.returnSession(id);
   }
   @PatchMapping("/api/v1/sessions/{sessionId}/progress")
   public ProgressUpdateDetails progressUpdate(@PathVariable String id,@RequestBody int timeWatch){
                SessionDetail s= sessionService.returnSession(id);
       Video v= new Video(101,20,120);
       if(timeWatch>v.totalTimeDuration) return null;
       int time=Math.max(0,Math.min(timeWatch,v.totalTimeDuration));
       s.setResumefrom(time);
       return progressImpl.saveProgress(s.getUser_id(),s.getVideoId(), timeWatch);
   }

   @PostMapping("/api/v1/sessions/{sessionId}/end")
    ProgressUpdateDetails endSesison(@PathVariable String id, @RequestBody int finaltime){
        SessionDetail s= sessionService.returnSession(id);
        s.setStatus(true);
        return progressImpl.saveProgress(s.getUser_id(),s.getVideoId(), finaltime);
   }
}
