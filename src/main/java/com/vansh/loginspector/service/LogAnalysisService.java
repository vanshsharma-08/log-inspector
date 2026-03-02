package com.vansh.loginspector.service;
import org.springframework.stereotype.Service;
import com.vansh.loginspector.parser.LogParser;
import com.vansh.loginspector.parser.ParseResult;
import com.vansh.loginspector.model.LogEntry;
import com.vansh.loginspector.model.LogLevel;
import com.vansh.loginspector.dto.LogSummaryResponse;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class LogAnalysisService{
    private final LogParser parser;

    public LogAnalysisService(LogParser parser){
        this.parser=parser;
    }
    public LogSummaryResponse analyze(String logs){
        ParseResult result =parser.parse(logs);

        List <LogEntry> entries=result.getEntries();
        int invalidLineCount=result.getInvalidLineCount();
        int totalLogs=entries.size();

        int errorCount=0;
        int unknownLevelCount=0;
        Map<String,Integer> errorsByService=new HashMap<>();

        for(LogEntry entry:entries){

            LogLevel level=entry.getLevel();
        if(level==LogLevel.ERROR){
            errorCount++;
        String service =entry.getService();
        errorsByService.merge(service,1,Integer::sum);
        }

        if (level==LogLevel.UNKNOWN){
            unknownLevelCount++;
        }
        }
    return new LogSummaryResponse(totalLogs,errorCount,invalidLineCount,unknownLevelCount,errorsByService);
        
    }
}