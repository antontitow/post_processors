package com.example.web.postproceesors;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@Data
public class Order implements Canceled {

    @Value("${additional}")
    private String additional;

    @PostConstruct
    public void init() {
        log.info("Create bean Order-{}", this.hashCode());
        log.info("additional-{}", additional);
    }

    String money;
    String address;

    @Override
    public void cancel() {
    }
}
