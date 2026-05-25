package btvn.ex4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleBusiness(
            BusinessException ex
    ) {

        log.warn("Business Exception: {}", ex.getMessage());

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "PROMO_INVALID");
        response.put("message", ex.getMessage());

        return response;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        log.warn(
                "Validation Exception: {}",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 400);
        response.put("errorCode", "PROMO_INVALID");
        response.put(
                "message",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleSystem(
            Exception ex
    ) {

        log.error("System Exception", ex);

        Map<String, Object> response =
                new HashMap<>();

        response.put("status", 500);
        response.put(
                "message",
                "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"
        );

        return response;
    }
}