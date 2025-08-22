package com.projects.auth_service.middleware;

import com.projects.auth_service.dto.ApiResponse;
import com.projects.auth_service.dto.ErrorResponse;
import com.projects.auth_service.dto.Metadata;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.Instant;

@Component
@RestControllerAdvice
public class ResponseMetadataAdvice implements ResponseBodyAdvice<Object> {

    @Autowired
    private HttpServletRequest request;

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return MappingJackson2HttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType contentType,
                                  Class<? extends HttpMessageConverter<?>> converterType,
                                  ServerHttpRequest req, ServerHttpResponse res) {
        Metadata meta = new Metadata();
        meta.setTimestamp(Instant.now());
        meta.setRequestId(MDC.get("requestId"));
        meta.setPath(req.getURI().getPath());

        if (body instanceof ApiResponse<?> apiResponse) {
            apiResponse.setMetadata(meta);
            return apiResponse;
        }

        return new ApiResponse<>(body, meta);

    }

}
