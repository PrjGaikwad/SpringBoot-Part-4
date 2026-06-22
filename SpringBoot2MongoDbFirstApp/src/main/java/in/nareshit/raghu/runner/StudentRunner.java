package in.nareshit.raghu.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.raghu.model.Student;
import in.nareshit.raghu.repo.StudentRepository;

@Component
public class StudentRunner implements CommandLineRunner {

	@Autowired
	private StudentRepository repo;
	
	@Override
	public void run(String... args) throws Exception {
     Student s1 =  repo.save(new Student(1, "aaa", 300.9));
      repo.save(new Student(2, "bbb", 400.0));
      repo.save(new Student(3, "ccc", 500.0));
      repo.save(new Student(4, "ddd", 600.0));
      
      System.out.println("primary key = "+ s1.getId());
      
      System.out.println("===================================");
      repo.findAll().forEach(System.out::println);
	}

}
