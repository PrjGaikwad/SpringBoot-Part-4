package in.nareshit.raghu.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

		var gst = cost * 12 / 100;
		var disc = cost * 20 / 100;

		p.setProdGst(gst);
		p.setProdDisc(disc);

		repo.save(p);

		return p.getProdid();
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> list = repo.findAll();
		return list;
	}

	@Override
	public Product getOneProduct(Integer id) {

		return repo.findById(id).orElseThrow(() -> new ProductNotFoundException("not Found" + id));

	}

	@Override
	public void deleteOneProduct(Integer id) {
		Product p =repo.findById(id).orElseThrow(()-> new ProductNotFoundException("not found" + id));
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
