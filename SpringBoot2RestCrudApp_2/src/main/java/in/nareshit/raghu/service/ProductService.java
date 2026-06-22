package in.nareshit.raghu.service;

import java.util.List;

import in.nareshit.raghu.model.Product;

public interface ProductService {

	Integer saveProduct(Product product);
    List<Product> getAllProducts();
    
     Product getOneProduct(Integer id);
     void deleteProduct(Integer id);
     
     boolean isProductExist(Integer id);
     
     void updateProduct(Product p);
}
