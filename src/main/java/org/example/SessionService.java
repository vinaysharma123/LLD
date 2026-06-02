package org.example;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class SessionService {
    Map<String,SessionDetail> mp;

    public SessionService(){
        mp= new HashMap<String,SessionDetail>();

    }
    public SessionDetail getSession(int id, int videoId){
        for(SessionDetail s: mp.values()){
            if(s.getUser_id()==id&& s.getVideoId()==videoId){
                return s;
            }
        }
        return null;
    }
    public void save(String id, SessionDetail s ){
            mp.put(id,s);
    }

    public SessionDetail returnSession(String id){

        return Optional.ofNullable(mp.get(id)).filter(x->x.getStatus()==Boolean.TRUE).orElse(null);
    }

}
