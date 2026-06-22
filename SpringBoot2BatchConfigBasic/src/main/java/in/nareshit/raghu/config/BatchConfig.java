package in.nareshit.raghu.config;

import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.nareshit.raghu.Processor.MyDataProcessor;
import in.nareshit.raghu.listner.MyDataListner;
import in.nareshit.raghu.reader.MyDataReader;
import in.nareshit.raghu.writer.MyDataWriter;

@EnableBatchProcessing
@Configuration
public class BatchConfig {

	
	//1. Reader Object
	    @Bean
	    public ItemReader<String> reader(){
	    	return new MyDataReader();
	    }
	//2. Processor Object
	    @Bean
	    public ItemProcessor<String, String> processor(){
	    	return new MyDataProcessor();
	    }
	//3. Writer Object
	    @Bean
	    public ItemWriter<String> writer(){
	    	return new MyDataWriter();
	    }
	//4. Listner Object
	    @Bean
	    public JobExecutionListener listner() {
	    	return new MyDataListner();
	    }
	//5. StepBuilderFactory Autowired
	    
	//6. Step Object
	//7. JobBuilderFactory Autowired
	//8. Job Object
}
