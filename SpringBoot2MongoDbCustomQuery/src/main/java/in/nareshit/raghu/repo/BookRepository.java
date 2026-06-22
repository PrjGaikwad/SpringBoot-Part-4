package in.nareshit.raghu.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import in.nareshit.raghu.model.Book;

public interface BookRepository extends MongoRepository<Book, Integer> {

	//sql: select * from Book where author=?
//   List<Book> findByAuthor(String author);
//   
//   List<Book> findByNoOfPagesLessThan(Integer noOfPages);
//   
//  List<Book> findByIdLessThanEqual(Integer id);
//  
//  List<Book> findByIdIn(List<Integer> ids);
//  
//  List<Book> findByAuthorAndBtype(String author, String btype);
	
	
	//=======================Projections================================
	//select title from Book where btype=?
	//fields - projections, values-restrictions
	
	@Query(fields= "{'id' : 0, 'title' : 1}", value = "{'btype' : ?0}")
	List<String> getDataA(String btype);
	
	@Query(fields = "{'id' : 0, 'title' : 1}", value = "{'btype' : ?0}")
	List<Book> getDataB(String btype);
	
	@Query(fields = "{'id' : 0, 'title' : 1, 'author' : 1, 'noOfPages' : 1}", value = "{'btype' : ?0}")
	List<Book> getDataC(String btype);
	
	@Query(value = "{'btype' : ?0}", count = true)
	Integer getDataD(String btype);
	
	@Query(value = "{'btype' : ?0}", sort = "{title : -1}")
	List<Book> getDataE(String btype);
	
}
 