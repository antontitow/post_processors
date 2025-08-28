package com.example.web.postproceesors;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class Aggregate {

    @PostConstruct
    public void init() {
        log.info("Create bean Aggregate");
    }
}
