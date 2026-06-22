package in.nareshit.raghu.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.raghu.model.Book;
import in.nareshit.raghu.repo.BookRepository;
//@Component
public class BookRunner implements CommandLineRunner {

	@Autowired
	private BookRepository repo;
	
	@Override
	public void run(String... args) throws Exception {
		repo.deleteAll();
    repo.save(new Book(101, "CoreJava", 150, "ABC", "BackEnd"));
    repo.save(new Book(102, "AdvanceJava", 130, "ABC", "BackEnd"));
    repo.save(new Book(103, "Spring", 160, "XYZ", "BackEnd"));
    repo.save(new Book(104, "Hibernate", 120, "XYZ", "BackEnd"));
    repo.save(new Book(111, "React", 200, "ABC", "FrontEnd"));
    repo.save(new Book(222, "Html", 300, "XYZ", "FrontEnd"));
    repo.save(new Book(333, "Css", 400, "XYZ", "FrontEnd"));
    repo.save(new Book(444, "HtmlCss", 450, "XYZ", "FrontEnd"));
    System.out.println("Data inserted");
	}

}
