package com.mycompany.smartcampusapi.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;

public class LinkedResourceNotFoundException extends WebApplicationException {
    public LinkedResourceNotFoundException(String message) {
        // Hocanın tam olarak görmek istediği 422 kodunu buraya zorunlu kılıyoruz!
        super(Response.status(422)
                .entity("{\"error\": \"" + message + "\"}")
                .build());
    }
}