package com.example.customer.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class LoggingInterceptor implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper((HttpServletRequest) request);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper((HttpServletResponse) response);
        chain.doFilter(wrappedRequest, wrappedResponse);
        logRequest(wrappedRequest);
        logResponse(wrappedRequest, wrappedResponse);
        wrappedResponse.copyBodyToResponse(); // Copia el body al response real después del log
    }

    private void logRequest(ContentCachingRequestWrapper request) {
        String method = request.getMethod();
        String url = request.getRequestURL().toString();
        String queryString = request.getQueryString();
        if (queryString != null) {
            url += "?" + queryString;
        }
        String headers = Collections.list(request.getHeaderNames())
                .stream()
                .map(h -> h + ": " + request.getHeader(h))
                .collect(Collectors.joining(", "));
        String body = "";
        byte[] buf = request.getContentAsByteArray();
        if (buf.length > 0) {
            body = new String(buf, StandardCharsets.UTF_8);
        }
        
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("\n=========== REQUEST ===========\n");
        logMessage.append("Path: [").append(method).append("] ").append(url).append("\n");
        logMessage.append("Headers: ").append(headers).append("\n");
        logMessage.append("Body: ").append(body).append("\n");
        logMessage.append("===============================");
        
        logger.info(logMessage.toString());
    }

    private void logResponse(HttpServletRequest request, ContentCachingResponseWrapper response) {
        String method = request.getMethod();
        String url = request.getRequestURL().toString();
        String queryString = request.getQueryString();
        if (queryString != null) {
            url += "?" + queryString;
        }
        String headers = response.getHeaderNames().stream()
                .map(h -> h + ": " + response.getHeader(h))
                .collect(Collectors.joining(", "));
        String body = "";
        byte[] buf = response.getContentAsByteArray();
        if (buf.length > 0) {
            body = new String(buf, StandardCharsets.UTF_8);
        }
        
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("\n=========== RESPONSE ===========\n");
        logMessage.append("Path: [").append(method).append("] ").append(url).append("\n");
        logMessage.append("Headers: ").append(headers).append("\n");
        logMessage.append("Body: ").append(body).append("\n");
        logMessage.append("================================");
        
        logger.info(logMessage.toString());
    }
}
