package in.nareshit.raghu.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import in.nareshit.raghu.exception.EmployeeNotFound;
import in.nareshit.raghu.model.Employee;

@RestController
public class EmployeeRestController {

	@GetMapping("/find/{id}")
	public ResponseEntity<Employee> getEmp(@PathVariable Integer id){
		
		if(id!=5) {
			throw new EmployeeNotFound("Employee not found"+ id);
		}
		
		return ResponseEntity.ok(new Employee(2,"aaa"));
	}
}
