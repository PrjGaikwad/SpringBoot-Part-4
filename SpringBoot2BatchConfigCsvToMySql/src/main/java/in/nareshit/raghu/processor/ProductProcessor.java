package in.nareshit.raghu.processor;

import org.springframework.batch.item.ItemProcessor;

import in.nareshit.raghu.model.Product;

public class ProductProcessor implements ItemProcessor<Product, Product>{

	@Override
	public Product process(Product item) throws Exception {
		var cost = item.getProdCost();
		
		var disc = cost *(20/100);
		var gst = cost *(10/100);
		
		item.setProdDisc(disc);
		item.setProdGst(gst);
		return item;
	}

}
