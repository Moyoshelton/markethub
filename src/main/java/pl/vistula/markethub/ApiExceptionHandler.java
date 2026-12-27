package pl.vistula.markethub;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestControllerAdvice public class ApiExceptionHandler {
@ExceptionHandler(ProductNotFoundException.class) ResponseEntity<Map<String,String>> missing(ProductNotFoundException e){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error",e.getMessage()));}
}
