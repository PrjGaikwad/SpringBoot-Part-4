package in.nareshit.raghu.service;

import java.util.List;

import in.nareshit.raghu.model.Product;

public interface IProductService {

   Integer saveProduct(Product p);
   List<Product> getAllProduct();
   
    Product getOneProduct(Integer id);
    
    void deleteOneProduct(Integer id);
    
    void updateProduct(Product p);
    
    boolean isProductExist(Integer id);
}
