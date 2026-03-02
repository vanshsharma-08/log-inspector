package com.vansh.loginspector.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;

import com.vansh.loginspector.service.LogAnalysisService;
import com.vansh.loginspector.dto.LogSummaryResponse;


@RestController
@RequestMapping("/logs")
public class LogController{

    private final LogAnalysisService service;
    public LogController(LogAnalysisService service){
        this.service=service;
    }

    @PostMapping("/analyze")
    public ResponseEntity<LogSummaryResponse> analyze(@RequestBody String logs){

        if(logs==null||logs.isBlank()){
            return ResponseEntity.badRequest().build();
        }
        LogSummaryResponse response=service.analyze(logs);
        return ResponseEntity.ok(response);
    }
}