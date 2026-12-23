package in.strikes.ExpenseTrackerAPI.exception;

import in.strikes.ExpenseTrackerAPI.dto.exception.ExceptionResponseDTO;
import in.strikes.ExpenseTrackerAPI.dto.exception.ValidationResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handleNotFound
            (RuntimeException exception, HttpServletRequest request){

        ExceptionResponseDTO dto = new ExceptionResponseDTO(
                          LocalDateTime.now()
                        , HttpStatus.NOT_FOUND.value()
                        , HttpStatus.NOT_FOUND.getReasonPhrase()
                        , exception.getMessage()
                        , request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(dto);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponseDTO> handleDuplicateException
            (DuplicateResourceException exception, HttpServletRequest request){

        ExceptionResponseDTO dto = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                exception.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(dto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationResponseDTO> handleValidation
            (MethodArgumentNotValidException exception, HttpServletRequest request){

        Map<String,String> error = new HashMap<>();
        exception.getBindingResult().getFieldErrors()
                .forEach(e -> error.put(e.getField(),e.getDefaultMessage()));

        ValidationResponseDTO dto = new ValidationResponseDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Validation Failed",
                request.getRequestURI(),
                error);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO> handleGenericException
            (Exception exception, HttpServletRequest request){

        ExceptionResponseDTO dto = new ExceptionResponseDTO(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                exception.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }
}
