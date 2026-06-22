package in.nareshit.raghu.reader;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;

public class MyDataReader implements ItemReader<String>{

	String data[] = {"you", "are", "winner","dont", "loose", "hope"};
	int count=0;
	
	@Override
	public String read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
		if(count<data.length) {
			return data[count++];
		}
		else {
			count=0;
		}
		return null;
	}

}
