package in.nareshit.raghu.handler;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.nareshit.raghu.exception.ProductNotFoundException;
import in.nareshit.raghu.model.ErrorData;

@RestControllerAdvice
public class CustomExceptionHandlerService {

	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorData> handleProductNotFoundException(
			ProductNotFoundException pne
			){ 
		return new ResponseEntity<ErrorData>(new ErrorData(pne.getMessage(), new Date().toString(), "Produt"), HttpStatus.NOT_FOUND);
	}
}

