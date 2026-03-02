package com.vansh.loginspector.parser;
import org.springframework.stereotype.Component;
import java.io.BufferedReader;
import java.io.StringReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import com.vansh.loginspector.model.LogLevel;
import com.vansh.loginspector.model.LogEntry;

@Component
public class LogParser{
    private static final DateTimeFormatter FORMATTER=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public ParseResult parse(String rawLogs){

        if(rawLogs==null){
            throw new IllegalArgumentException("rawLogs cannot be null.");
        }

        int invalidLineCount=0;
        List <LogEntry> entries =new ArrayList<>();

      try  ( BufferedReader reader =new BufferedReader(new StringReader(rawLogs))){
        String line;
            while((line =reader.readLine())!=null){
                
                if(line.isBlank()){
                    continue;
                }

                try{
                    LogEntry entry=parseLine(line);
                    entries.add(entry);
                }
                catch(IllegalArgumentException e){
                    invalidLineCount++;
                }
            }
            }
            catch(IOException e){
                    throw new RuntimeException("Error loading logs "+e);
                }
          return new ParseResult(entries,invalidLineCount);
    }
    private LogEntry parseLine(String line){
        if (line.length()<20){
            throw new IllegalArgumentException("Line too short.");
        }
        //extracting timestamp
        String timestampPart=line.substring(0,19);
        //extract level 
        String remaining=line.substring(20);
        int firstSpace=remaining.indexOf(' ');
        if(firstSpace==-1){
            throw new IllegalArgumentException("Missing level or service.");
        }
        String levelPart= remaining.substring(0,firstSpace);
        //extract service
        int separatorIndex=remaining.indexOf(" - ");
        if(separatorIndex==-1){
            throw new IllegalArgumentException("Missing Message Separator.");
        }
        String servicePart=remaining.substring(firstSpace+1,separatorIndex);
        //extract message
        String messagePart =remaining.substring(separatorIndex+3);
    //Convert TimeStamp
    Instant timestamp;
       try {
        LocalDateTime datetime=LocalDateTime.parse(timestampPart,FORMATTER);
        timestamp=datetime.toInstant(ZoneOffset.UTC);
       }
       catch(Exception e){
        throw new IllegalArgumentException("Invalid timestamp.");
       }
       //convert level
       LogLevel level=LogLevel.from(levelPart);

       return new LogEntry(timestamp,level,servicePart,messagePart);
    }
    }
