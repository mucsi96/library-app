package io.github.mucsi96.libraryapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.github.mucsi96.libraryapp.controller.LoanItemController;

/**
 * Serves the public controllers under {@code /api}. The spring-app chart routes
 * only {@code /api} to the server and does not rewrite the path, so actuator
 * stays at {@code /actuator}, reachable only from inside the cluster.
 */
@Configuration
public class ApiPathConfiguration implements WebMvcConfigurer {

    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.addPathPrefix("/api",
                HandlerTypePredicate.forBasePackageClass(LoanItemController.class));
    }
}
