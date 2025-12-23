package com.security.app.exceptions;

import java.time.OffsetDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)

public class ApiError {
	private OffsetDateTime timestamp = OffsetDateTime.now();//guarda fehcayhora del evento
    private int status;//Código HTTP del error
    private String error;//descripcion del error
    private String message;//mensaje detallado
    private String path;//ruta donde el error
    private List<FieldErrorItem> fieldErrors;//lista de erores campos especificos

    public static class FieldErrorItem {// clase interna error mas especifico
        public String field;
        public String message;
        public FieldErrorItem(String field, String message) {
            this.field = field; this.message = message;
        }
    }

    public ApiError() {}
    public ApiError(int status, String error, String message, String path) {
        this.status = status; this.error = error; this.message = message; this.path = path;
    }
	public OffsetDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(OffsetDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public List<FieldErrorItem> getFieldErrors() {
		return fieldErrors;
	}
	public void setFieldErrors(List<FieldErrorItem> fieldErrors) {
		this.fieldErrors = fieldErrors;
	}


    
    
}

