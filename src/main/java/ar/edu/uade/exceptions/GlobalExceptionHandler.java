package ar.edu.uade.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@Order(-1)
@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(PersonaException.class)
    public ResponseEntity<String> handlePersonaException(PersonaException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    @ExceptionHandler(EdificioException.class)
    public ResponseEntity<String> handleEdificioException(EdificioException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    @ExceptionHandler(UnidadException.class)
    public ResponseEntity<String> handleUnidadException(UnidadException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    @ExceptionHandler(ReclamoException.class)
    public ResponseEntity<String> handleReclamoException(ReclamoException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    @ExceptionHandler(UsuarioException.class)
    public ResponseEntity<String> handleUsuarioException(UsuarioException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    @ExceptionHandler(TipoReclamoException.class)
    public ResponseEntity<String> handleUsuarioException(TipoReclamoException e) {
        HttpStatus httpStatus = checkType(e.getMessage());
        return new ResponseEntity<>(e.getMessage(),httpStatus );
    }
    private HttpStatus checkType(String msg)
    {
        HttpStatus httpStatus=HttpStatus.BAD_REQUEST;
        if(msg.contains("encontrado")|| msg.contains("encontrada"))
        {
            httpStatus = HttpStatus.NOT_FOUND;
        }
        else if(msg.contains("existe"))
        {
            httpStatus = HttpStatus.CONFLICT;
        }
        else if(msg.contains("autorizado" )|| msg.contains("autorizada"))
        {
            httpStatus = HttpStatus.UNAUTHORIZED;
        }
        else if(msg.contains("invalido"))
        {
            httpStatus = HttpStatus.NOT_MODIFIED;
        } else if (msg.contains("incorrectas")) {
            httpStatus = HttpStatus.BAD_REQUEST;
        } else if (msg.contains("autenticacion")) {
            httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return httpStatus;
    }
}
