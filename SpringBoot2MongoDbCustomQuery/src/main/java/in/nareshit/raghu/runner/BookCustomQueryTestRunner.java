package in.nareshit.raghu.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.raghu.repo.BookRepository;

@Component
public class BookCustomQueryTestRunner implements CommandLineRunner {

	@Autowired
	private BookRepository repo;

	@Override
	public void run(String... args) throws Exception {
//     repo.findByAuthor("ABC").forEach(System.out::println);

//     repo.findByNoOfPagesLessThan(200).forEach(System.out::println);

//		repo.findByIdLessThanEqual(104).forEach(System.out::println);

//		repo.findAll().forEach(System.out::println);

//		repo.findByIdIn(Arrays.asList(101, 102, 103)).forEach(System.out::println);

//		repo.findByAuthorAndBtype("ABC", "BackEnd").forEach(System.out::println);

//	==================================================================

//		repo.getDataA("BackEnd").forEach(System.out::println);

//		repo.getDataB("BackEnd")
//		.stream()
//		.map(b -> b.getTitle())
//		.forEach(System.out::println);

//		repo.getDataC("FrontEnd").forEach(System.out::println);

//	     System.out.println(repo.getDataD("BackEnd"));

		repo.getDataE("BackEnd").forEach(System.out::println);

	}

}
