package com.vansh.loginspector.dto;
import java.util.Map;
public class LogSummaryResponse{
    private final int totalLogs;
    private  final int errorCount;
    private final int invalidLineCount;
    private final int unknownLevelCount;
    private final Map<String,Integer> errorsByService; //Map is interface .HashMap is concrete implementation of Map .
    public LogSummaryResponse(int totalLogs,int errorCount,int invalidLineCount,int unknownLevelCount,Map<String,Integer> errorsByService){
        if(totalLogs<0){
            throw new IllegalArgumentException("totalLogs cannot be negative.");
        }
        if(errorCount<0){
            throw new IllegalArgumentException("errorCount cannot be negative.");
        }
        if(invalidLineCount<0){
            throw new IllegalArgumentException("invalidLineCount cannot be negative.");

        }
        if(unknownLevelCount<0){
            throw new IllegalArgumentException("unknownLevelCount cannot be negative.");

        }
        if(errorsByService==null){
            throw new IllegalArgumentException("errorsByService cannot be null.");
    }
    this.totalLogs=totalLogs;
    this.errorCount=errorCount;
    this.invalidLineCount=invalidLineCount;
    this.unknownLevelCount=unknownLevelCount;
    this.errorsByService=Map.copyOf(errorsByService);//.copyOf() guarantees immutability
    }
    public int getTotalLogs(){
        return totalLogs;
    }
    public int getErrorCount(){
        return errorCount;
    }
    public int getInvalidLineCount(){
        return invalidLineCount;
    }
    public int getUnknownLevelCount(){
        return unknownLevelCount;
    }
    public Map<String,Integer> getErrorsByService(){
        return errorsByService;
    }
}