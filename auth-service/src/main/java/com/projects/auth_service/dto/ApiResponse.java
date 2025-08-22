package com.projects.auth_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private T data;
    private ErrorResponse error;
    private Metadata metadata;

    public ApiResponse(T data, Metadata metadata) {
        this.data = data;
    }

    public ApiResponse(ErrorResponse error, Metadata metadata) {
        this.error = error;
    }

}
