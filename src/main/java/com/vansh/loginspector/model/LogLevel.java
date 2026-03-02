package com.vansh.loginspector.model;
public enum LogLevel{
    INFO,
    WARN,
    ERROR,
    UNKNOWN;//must end with semicolons after constants end if want method in enums
    
public static  LogLevel from(String log){
    if (log==null || log.isBlank()) {
        return LogLevel.UNKNOWN;
    }
    String normalized=log.trim().toUpperCase();//never mutate input string unnecessarily
    for (LogLevel  level :LogLevel.values()){
        if(level.name().equals(normalized)){
            return level;
        }
    }
    return UNKNOWN;//inside enums we can use contants easily
}
}