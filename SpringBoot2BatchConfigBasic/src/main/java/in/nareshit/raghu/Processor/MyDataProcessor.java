package in.nareshit.raghu.Processor;

import org.springframework.batch.item.ItemProcessor;

public class MyDataProcessor implements ItemProcessor<String, String>{

	@Override
	public String process(String item) throws Exception {
		System.out.println("From Processor "+item);
		return item.toUpperCase();
	}

}
