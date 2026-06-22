package in.nareshit.raghu.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class EmployeeNotFound extends RuntimeException{

	public EmployeeNotFound() {
		super();
	}
	
	public EmployeeNotFound(String message) {
		super(message);
	}
}
