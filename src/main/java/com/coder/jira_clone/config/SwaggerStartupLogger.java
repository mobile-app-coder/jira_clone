package com.coder.jira_clone.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SwaggerStartupLogger {

  @Value("${server.port}")
  private String port;

  @Value("${server.servlet.context-path:}")
  private String contextPath;

  @EventListener(ApplicationReadyEvent.class)
  public void logSwaggerUrl() {
    String base = "http://localhost:" + port + contextPath;

    System.out.println("====================================");
    System.out.println("Swagger UI        : " + base + "/swagger-ui.html");
    System.out.println("OpenAPI JSON      : " + base + "/v3/api-docs");
    System.out.println("====================================");
  }
}