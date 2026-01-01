package com.company.oms.config.web;

import com.company.oms.common.dto.ApiErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Intercepts incoming HTTP requests to log and validate headers.
 */
@Component
public class RequestHeaderInterceptor implements HandlerInterceptor {

    private static final Logger log =
            LoggerFactory.getLogger(RequestHeaderInterceptor.class);

    private static final String REQUEST_ID = "X-Request-Id";
    private static final String CLIENT_ID  = "X-Client-Id";

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        String requestId = request.getHeader(REQUEST_ID);
        String clientId  = request.getHeader(CLIENT_ID);

        if (requestId == null || requestId.isBlank()
                || clientId == null || clientId.isBlank()) {

            log.error("Missing mandatory headers | uri={}", request.getRequestURI());

            ApiErrorResponse errorResponse =
                    new ApiErrorResponse(
                            "BAD_REQUEST",
                            "Missing mandatory headers: X-Request-Id, X-Client-Id"
                    );

            response.setStatus(HttpStatus.BAD_REQUEST.value());
            response.setContentType("application/json");

            response.getWriter().write(
                    objectMapper.writeValueAsString(errorResponse)
            );

            return false; // stop request
        }

        // Store values for downstream usage
        request.setAttribute(REQUEST_ID, requestId);
        request.setAttribute(CLIENT_ID, clientId);

        log.debug("Incoming request | requestId={} | clientId={}",
                requestId, clientId);

        return true;
    }
}
