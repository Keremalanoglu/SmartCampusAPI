package com.mycompany.smartcampusapi.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class SensorUnavailableException extends WebApplicationException {
    public SensorUnavailableException(String message) {
        // Hocanın tam olarak görmek istediği 403 kodunu zorunlu kılıyoruz!
        super(Response.status(403)
                .entity("{\"error\": \"" + message + "\"}")
                .build());
    }
}