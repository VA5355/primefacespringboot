package com.example.app.config;

import javax.faces.webapp.FacesServlet;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FacesConfig {

    @Bean
    public ServletRegistrationBean<FacesServlet> facesServlet() {
        return new ServletRegistrationBean<>(new FacesServlet(), "*.xhtml");
    }
}
