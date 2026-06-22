package in.nareshit.raghu.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.raghu.exception.ProductNotFoundException;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.repo.ProductRepository;
import in.nareshit.raghu.service.IProductService;
@Service
public class ProductServiceImpl implements IProductService {

	@Autowired
	private ProductRepository repo;
	
	@Override
	public Integer saveProduct(Product p) {
		var cost = p.getProdCost();
		
		var gst = cost *12/100;
		var disc = cost *20/100;
		
		p.setProdGst(gst);
		p.setProdDisc(disc);
		
		p = repo.save(p);
		return p.getProdId();
	}

	@Override
	public List<Product> getAllProduct() {
	List<Product> list = repo.findAll();
		return list;
	}

	@Override
	public Product getOneProduct(Integer id) {
		
//	 Optional<Product> opt =repo.findById(id);
//	 
//	 if(opt.isPresent()) {
//		 Product p = opt.get();
//		 return p;
//	 }
//	 else {
//		 throw new ProductNotFoundException("Product "+ id + "not exist");
//	 }
		
		return repo.findById(id).orElseThrow(()-> new ProductNotFoundException("not found"+ id));
		
	}

	@Override
	public void deleteOneProduct(Integer id) {
		 Product p =repo.findById(id).orElseThrow(()-> new ProductNotFoundException("not found"+ id));
		 repo.delete(p);
	}

	@Override
	public boolean isProductExist(Integer id) {
		return repo.existsById(id);
	}
	
	@Override
	public void updateProduct(Product p) {
		var cost = p.getProdCost();
		
		var gst = cost *12/100;
		var disc = cost *20/100;
		
		p.setProdGst(gst);
		p.setProdDisc(disc);
		
		p=repo.save(p);
	}
}
