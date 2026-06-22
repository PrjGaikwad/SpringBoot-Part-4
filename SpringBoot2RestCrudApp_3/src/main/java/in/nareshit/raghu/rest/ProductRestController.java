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

import in.nareshit.raghu.Exception.ProductNotFoundException;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductRestController {

	@Autowired
	private ProductService service;

	@PostMapping
	public ResponseEntity<String> saveProduct(@RequestBody Product p) {

		Integer id = service.saveProduct(p);
		return new ResponseEntity<String>("product " + id + " Saved", HttpStatus.OK);
	}

	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAllProduct() {

		List<Product> list = service.getAllProducts();
		return new ResponseEntity<List<Product>>(list, HttpStatus.OK);
	}

	@GetMapping("{id}")
	public ResponseEntity<?> getOneProduct(@PathVariable("id") Integer id) {
		ResponseEntity<?> resp = null;
		try {
			Product p = service.getOneProduct(id);
			resp = new ResponseEntity<Product>(p, HttpStatus.OK);
		} catch (ProductNotFoundException pne) {
			throw pne;
		} catch (Exception e) {
			resp = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unbale to Fetch Product");
		}
		return resp;

	}

	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteOneProduct(@PathVariable("id") Integer id) {

		ResponseEntity<String> resp = null;
		try {
			service.deleteOneProduct(id);
			resp = new ResponseEntity<String>("Product Deleted", HttpStatus.OK);
		} catch (ProductNotFoundException pne) {
			throw pne;
		} catch (Exception e) {
			resp = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unable to fetch Product");
		}
		return resp;

	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable("id") Integer id, @RequestBody Product p) {

		if (service.isProductExist(id)) {
			p.setProdid(id);
			service.updateProduct(p);
			return ResponseEntity.ok("product updated");
		} else {
			throw new ProductNotFoundException("product " + id + " not found");
		}

	}

}
