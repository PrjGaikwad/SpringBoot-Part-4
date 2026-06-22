package in.nareshit.raghu.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.nareshit.raghu.model.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeRestController {

	@GetMapping("/show")
	public ResponseEntity<String> getMessage(){
		return ResponseEntity.ok("Hello");
	}
	
	@GetMapping("/One/{id}")
	public ResponseEntity<Employee> getOneEmployee(
			@PathVariable ("id") Integer id
			){
		return ResponseEntity.ok(new Employee(1, "aa", 200.0));
	}
}
