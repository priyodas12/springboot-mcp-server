package lab.azure.springbootmcpserver.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mongodb.MongoException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MongoException.class)
	public ResponseEntity<Map<String, Object>> handleMongoException(MongoException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", Instant.now().toString());
		error.put("error", "MongoDB Exception");
		error.put("message", ex.getMessage());
		error.put("code", ex.getCode());
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, Object>> handleGenericException(MongoException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", Instant.now().toString());
		error.put("error", "Generic Exception");
		error.put("message", ex.getMessage());
		error.put("code", "20001");
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
