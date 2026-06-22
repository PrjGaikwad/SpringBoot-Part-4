package in.nareshit.raghu.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import in.nareshit.raghu.model.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

}
