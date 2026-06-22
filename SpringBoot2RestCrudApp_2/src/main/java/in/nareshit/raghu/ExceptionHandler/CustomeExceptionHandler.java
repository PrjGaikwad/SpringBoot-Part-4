package in.nareshit.raghu.ExceptionHandler;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import in.nareshit.raghu.Exception.ProductNotFoundException;
import in.nareshit.raghu.model.ErrorData;

@RestControllerAdvice
public class CustomeExceptionHandler {

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorData> handleProductNotFoundException(
			ProductNotFoundException pne
			){
		return new ResponseEntity<ErrorData>(new ErrorData(pne.getMessage(), new Date().toString(), "product"), HttpStatus.NOT_FOUND);
	}
}
