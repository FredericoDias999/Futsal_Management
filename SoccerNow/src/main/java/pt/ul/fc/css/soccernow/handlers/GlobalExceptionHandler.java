package pt.ul.fc.css.soccernow.handlers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pt.ul.fc.css.soccernow.exceptions.JogoInUseException;

/*@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(JogoInUseException.class)
  public ResponseEntity<Map<String, String>> handleJogoInUse(JogoInUseException ex) {
    ex.printStackTrace(); // Log to console
    Map<String, String> body = new HashMap<>();
    body.put("error", ex.getMessage());
    return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
    ex.printStackTrace(); // Log to console
    return ResponseEntity.badRequest().body(ex.getMessage());
  }

  @ExceptionHandler(IllegalStateException.class)
  public ResponseEntity<String> IllegalStateException(IllegalStateException ex) {
    ex.printStackTrace(); // Log to console
    return ResponseEntity.badRequest().body(ex.getMessage());
  }

  // Optional: Handle fallback cases
  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {
    Map<String, String> body = new HashMap<>();
    ex.printStackTrace(); // Log to console
    body.put("error", "Internal server error");
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
  }
}*/

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(JogoInUseException.class)
  public ResponseEntity<Map<String, String>> handleJogoInUse(JogoInUseException ex) {
    return buildResponse(ex, HttpStatus.CONFLICT);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
    return buildResponse(ex, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(IllegalStateException.class)
  public ResponseEntity<Map<String, String>> handleIllegalState(IllegalStateException ex) {
    return buildResponse(ex, HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {
    return buildResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno do servidor.");
  }

  private ResponseEntity<Map<String, String>> buildResponse(Exception ex, HttpStatus status) {
    return buildResponse(ex, status, ex.getMessage());
  }

  private ResponseEntity<Map<String, String>> buildResponse(Exception ex, HttpStatus status, String message) {
    ex.printStackTrace(); // still log for server visibility
    Map<String, String> body = new HashMap<>();
    body.put("error", message);
    return ResponseEntity.status(status).body(body);
  }
}