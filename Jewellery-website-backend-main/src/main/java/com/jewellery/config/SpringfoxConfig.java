package com.jewellery.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.RequestMappingInfoHandlerMapping;
import springfox.documentation.spring.web.plugins.WebMvcRequestHandlerProvider;

import javax.annotation.PostConstruct;
import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class SpringfoxConfig {

    @Autowired
    private ApplicationContext applicationContext;

    @PostConstruct
    public void fixSpringfoxCompatibility() {
        try {
            // This is a workaround for Spring Boot 2.7+ compatibility with Springfox 3.0.0
            // The issue is that Springfox tries to access patternsCondition which is null in newer Spring versions
            List<RequestMappingInfoHandlerMapping> handlerMappings = 
                applicationContext.getBeansOfType(RequestMappingInfoHandlerMapping.class)
                    .values().stream().collect(Collectors.toList());
            
            for (RequestMappingInfoHandlerMapping handlerMapping : handlerMappings) {
                if (handlerMapping.getClass().getName().contains("WebMvcRequestHandlerProvider")) {
                    Field patternsCondition = handlerMapping.getClass().getDeclaredField("patternsCondition");
                    patternsCondition.setAccessible(true);
                    patternsCondition.set(handlerMapping, null);
                }
            }
        } catch (Exception e) {
            // Ignore the exception as this is just a compatibility fix
        }
    }
}
