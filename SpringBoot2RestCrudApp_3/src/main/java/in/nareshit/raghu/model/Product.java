package in.nareshit.raghu.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Product {

	@Id
	@GeneratedValue
	public Integer prodid;
	
	public String prodCode;
	public Double prodCost;
	
	public Double prodGst;
	public Double prodDisc;
	
}
