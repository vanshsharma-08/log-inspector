package com.vansh.loginspector.parser;
import java.util.List;
import com.vansh.loginspector.model.LogEntry;
public class ParseResult{

    private final List<LogEntry> entries ;
    private final int invalidLineCount;


   public ParseResult(List<LogEntry> entries,int invalidLineCount){
    if(entries ==null){
        throw new IllegalArgumentException("entries cannot be null.");
    }
    if(invalidLineCount<0){
        throw new IllegalArgumentException("invalidLineCount cannot be negative.");
    }
    this.entries=List.copyOf(entries);//to make list unmodifiable
    this.invalidLineCount=invalidLineCount;

   }

    public List<LogEntry> getEntries(){
        return entries;
    }

    public int getInvalidLineCount(){
        return invalidLineCount;
    }
}
