package com.example.customer.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

/**
 * Interceptor para agregar el traceId y spanId de la petición a los logs.
 * Utiliza Micrometer Tracing para trazabilidad distribuida.
 */
@Component
public class TraceIdInterceptor implements HandlerInterceptor {

    private final static String TRACE_ID_HEADER = "traceId";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (request.getHeader(TRACE_ID_HEADER) == null) {
            String traceId = getUUID("t");
            String spanId = getUUID("s");
            MDC.put("traceId", traceId);
            MDC.put("spanId", spanId);
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        MDC.remove("traceId");
        MDC.remove("spanId");
    }

    private String getUUID(String key) {
        return key + UUID.randomUUID().toString();
    }
}