package com.vansh.loginspector.model;
import java.time.Instant;
public class LogEntry{
    private final Instant timestamp;
    private final LogLevel level;
    private final String service;
    private final String message;
   public LogEntry(Instant timestamp,LogLevel level,String service,String message){
        if(timestamp==null){
            throw new IllegalArgumentException("Timestamp canoot be null.");
        }
        if(level==null){
            throw new IllegalArgumentException("Level canoot be null.");
        }
        if(service==null || service.trim().isBlank()){
            throw new IllegalArgumentException("Service canoot be blank.");
        }
        if(message==null){
            throw new IllegalArgumentException("Message canoot be null.");
        }
        this.timestamp=timestamp;
        this.level=level;
        this.service=service.trim();
        this.message=message;
    }
       public Instant getTimestamp(){
        return timestamp;
    }
      public LogLevel getLevel(){
        return level;
    }
     public String getService(){
        return service;
    } 
     public String getMessage(){
        return message;
    }
}