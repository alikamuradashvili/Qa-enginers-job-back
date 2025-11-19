package com.qa.qa_engineers_backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger {

    private static final Logger log = LoggerFactory.getLogger(StartupLogger.class);
    private final Environment env;

    public StartupLogger(Environment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logSwaggerLinks() {
        Integer port = env.getProperty("local.server.port", Integer.class);
        if (port == null) {
            port = env.getProperty("server.port", Integer.class, 8080);
        }

        String base = "http://localhost:" + port;
        log.info("Swagger UI: {}/swagger-ui/index.html", base);
        log.info("OpenAPI JSON: {}/v3/api-docs", base);
    }
}

