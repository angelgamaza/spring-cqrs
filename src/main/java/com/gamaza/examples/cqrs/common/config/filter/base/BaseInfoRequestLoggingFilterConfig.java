package com.gamaza.examples.cqrs.common.config.filter.base;

import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.NonNull;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

/**
 * Custom request logging filter that logs request details at INFO level
 */
public class BaseInfoRequestLoggingFilterConfig extends CommonsRequestLoggingFilter {

    // Class constants
    private static final String ACTUATOR_PATH = "/actuator";

    public BaseInfoRequestLoggingFilterConfig() {
        this.setIncludeQueryString(true);
        this.setIncludePayload(true);
        this.setMaxPayloadLength(10000);
        this.setIncludeHeaders(false);
    }

    @Override
    protected boolean shouldLog(HttpServletRequest request) {
        if (request.getRequestURI().startsWith(ACTUATOR_PATH)) {
            return logger.isDebugEnabled();
        }
        return logger.isInfoEnabled();
    }

    @Override
    protected void beforeRequest(@NonNull HttpServletRequest request, @NonNull String message) {
        logger.info(message);
    }

    @Override
    protected void afterRequest(@NonNull HttpServletRequest request, @NonNull String message) {
        logger.info(message);
    }

}
