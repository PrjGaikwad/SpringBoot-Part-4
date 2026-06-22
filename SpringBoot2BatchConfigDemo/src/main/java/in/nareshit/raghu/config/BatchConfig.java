package in.nareshit.raghu.config;

import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.nareshit.raghu.listner.MyJobListner;
import in.nareshit.raghu.processor.MyItemProcessor;
import in.nareshit.raghu.reader.MyItemReader;
import in.nareshit.raghu.writer.MyItemWriter;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

	// 1.Item Reader object
	@Bean
	public ItemReader<String> reader() {
		return new MyItemReader();
	}

	//2. Item processor object
	@Bean
	public ItemProcessor<String, String> processor() {
		return new MyItemProcessor();
	}

	//3. Item Writer object
	@Bean
	public ItemWriter<String> writer() {
		return new MyItemWriter();
	}
	
	//4. JobExecutionListner object
	@Bean
	public JobExecutionListener listner() {
		return new MyJobListner();
	}
	//5. StepBuilderFactory AutoWire
	
	//6. Step object configuration
	//7. Job BuilderFactory Autowire
	//8. Job object configuration
	
	
}
