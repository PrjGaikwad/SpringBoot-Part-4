package in.nareshit.raghu.writer;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class MyDataWriter implements ItemWriter<String>{

	@Override
	public void write(Chunk<? extends String> chunk) throws Exception {
		System.out.println("From Writer "+chunk);
	}

}
