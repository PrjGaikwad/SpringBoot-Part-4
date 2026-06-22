package in.nareshit.raghu.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.nareshit.raghu.exception.ProductNotFoundException;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.service.IProductService;

@RestController
@RequestMapping("/products")
public class ProductRestController {

	@Autowired
	private IProductService service;
	
	@PostMapping
	public ResponseEntity<String> saveProduct(@RequestBody Product product){
		Integer id = service.saveProduct(product);
		return new ResponseEntity<String>("Product saved "+ id, HttpStatus.OK);
		
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<Product>> getAllProducts(){
		
		List<Product> list = service.getAllProduct();
		return new ResponseEntity<List<Product>>(list, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getOneProduct(
			@PathVariable("id") Integer id
			){
		
		ResponseEntity<?> resp = null;
		try {
			Product p = service.getOneProduct(id);
			resp = new ResponseEntity<Product>(p, HttpStatus.OK);
		}
		catch(ProductNotFoundException pne) {
			throw pne;
		}
		catch(Exception e) {
			resp = new ResponseEntity<String>("Unable to fetch product", HttpStatus.INTERNAL_SERVER_ERROR);
			e.printStackTrace();
		}
		return resp;
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteOneProduct(
			@PathVariable("id") Integer id
			){
		
		ResponseEntity<String> resp = null;
		try {
			service.deleteOneProduct(id);
			 resp = ResponseEntity.ok("product deleted");
		}
		catch(Exception e) {
			resp = new ResponseEntity<String>("product not found", HttpStatus.INTERNAL_SERVER_ERROR);
			e.printStackTrace();
		}
		return resp;
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateProduct(
			@PathVariable("id") Integer id, 
			@RequestBody Product p
			){
		
		if(service.isProductExist(id)) {
			p.setProdId(id);
			service.updateProduct(p);
			return ResponseEntity.ok("product updated");
		}
		else {
			throw new ProductNotFoundException("product" +id+"not exist todo update");
		}
	}
	
}
