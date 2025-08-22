package com.ruan.frameblog.exceptions;

import java.time.Instant;

public class Exception {

    private Instant timestamp;
    private Integer status;
    private String message;
    private String error;
    private String path;

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Exception (){


    }

    public void setStatus(int value) {
    }

    public void setError(String resourceNotFound) {
    }

    public void setMessage(String message) {
    }

    public void setPath(String requestURI) {
    }
}
