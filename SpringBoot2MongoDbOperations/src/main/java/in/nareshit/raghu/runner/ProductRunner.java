package in.nareshit.raghu.runner;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.raghu.model.Customer;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.model.Vendor;
import in.nareshit.raghu.repo.ProductRepository;
@Component
public class ProductRunner implements CommandLineRunner {

	@Autowired
	public ProductRepository repo;
	
	@Override
	public void run(String... args) throws Exception {
        repo.deleteAll();
		
		Product p = new Product();
		p.setPid(1);
		p.setPcode("aaa");
		p.setPcost(300.0);
		p.setColors(List.of("red", "blue", "black"));
		p.setMcode(Map.of(
				"cb50", 50,
				"et25", 25,
				"wb30", 30,
				"rt15", 15
				));
		
		p.setVob(new Vendor("Nit", "Contract", "Hyd"));
		
		p.setCob(List.of(
				new Customer(1, "aa", "sdf"),
				new Customer(2, "bb", "sgs"),
				new Customer(3, "cc", "sgd"),
				new Customer(4, "dd", "sdf")
				));
		
		p = repo.save(p);
		
		
		System.out.println("Product saved"+ p.getId());
	}

}
