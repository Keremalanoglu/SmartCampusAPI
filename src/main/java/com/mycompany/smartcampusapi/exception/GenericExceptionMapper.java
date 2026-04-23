package com.mycompany.smartcampusapi.exception;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Throwable> {
    @Override
    public Response toResponse(Throwable ex) {
        
        // Eğer hata standart bir yönlendirme/bulunamama (404 vb.) hatasıysa, ona hiç dokunma
        if (ex instanceof WebApplicationException) {
            return ((WebApplicationException) ex).getResponse();
        }
        
        // Gerçekten kodumuzda bir hata çıkarsa burası çalışsın
        ex.printStackTrace(); 
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\": \"Sunucuda beklenmeyen bir hata oluştu.\"}")
                .build();
    }
}