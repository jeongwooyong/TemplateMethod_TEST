package com.example.advanced;

import com.example.advanced.trace.logtrace.FieldLogTrace;
import com.example.advanced.trace.logtrace.LogTrace;
import com.example.advanced.trace.logtrace.ThreadLocalLogTrace;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LogTraceConfig {


//    public LogTrace LogTrace(){
//        return new FieldLogTrace();
//    }
    @Bean
    public LogTrace LogTrace(){
        return new ThreadLocalLogTrace();
    }
}
