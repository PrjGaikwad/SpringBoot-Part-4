package in.nareshit.raghu.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.nareshit.raghu.Exception.ProductNotFoundException;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.repo.ProductRepository;
import in.nareshit.raghu.service.ProductService;
@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository repo;
	
	@Override
	public Integer saveProduct(Product p) {
		
	 var cost = p.getProdCost();
	 
	 var gst = cost * 12/100;
	 var disc = cost *20/100;
	 
	 p.setProdGst(gst);
	 p.setProdDisc(disc);
		
	 repo.save(p);
		return p.getProid();
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> list = repo.findAll();
		return list;
	}
	
	@Override
	public Product getOneProduct(Integer id) {
		Product p =repo.findById(id).orElseThrow(()-> new ProductNotFoundException("Product "+id+" not found"));
		return p;
	}
	
	@Override
	public void deleteProduct(Integer id) {
		Product p= repo.findById(id).orElseThrow(()-> new ProductNotFoundException("product not Found"));
		repo.delete(p);
	    
	}
	
	@Override
	public boolean isProductExist(Integer id) {
		return repo.existsById(id);
		
	}
	
	@Override
	public void updateProduct(Product p) {
		
		var cost = p.getProdCost();
		
		var gst = cost*12/100;
		var disc = cost*20/100;
		
		p.setProdGst(gst);
		p.setProdDisc(disc);
		
		repo.save(p);
	}

}
