package com.gamaza.examples.cqrs.command.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Logger declaration
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // Injected utilities
    private final HttpServletRequest request;

    public LoggingAspect(HttpServletRequest request) {
        this.request = request;
    }

    @Pointcut("execution(* com.gamaza.examples.cqrs.command.controller..*.*(..))")
    private void controllerPointcut() {
        // Pointcut definition
    }

    @Pointcut("execution(* com.gamaza.examples.cqrs.command.service..*.*(..))")
    private void servicePointcut() {
        // Pointcut definition
    }

    @Before(value = "controllerPointcut()")
    public void beforeControllerFunctions() {
        String httpMethod = request.getMethod();
        String requestURI = request.getRequestURI();
        log.debug("{} {}", httpMethod, requestURI);
    }

    @Before(value = "servicePointcut()")
    public void beforeServiceFunctions(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.debug("Executing {}.{}()", className, methodName);
    }

}
