package coplem.dailycodebuffer.OrderService.external.client.decoder;

import java.io.IOException;


import com.fasterxml.jackson.databind.ObjectMapper;

import coplem.dailycodebuffer.OrderService.exception.CustomeException;
import coplem.dailycodebuffer.OrderService.external.client.response.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class CustomErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String s, Response response) {
        ObjectMapper objectMapper 
        = new ObjectMapper();

        log.info("::{}",response.request().url());
        log.info("::{}",response.request().headers());

        try {
            ErrorResponse errorResponse = objectMapper.readValue(response.body().asInputStream(), ErrorResponse.class);

            return new CustomeException(errorResponse.getErrorMessage(), 
            errorResponse.getErrorCode(),
            response.status());

        } catch (IOException e) {
            throw new CustomeException("Internal Server Errir","Internal_server_error",500);
        }
    }
}
