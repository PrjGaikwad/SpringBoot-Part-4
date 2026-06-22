package in.nareshit.raghu.config;

import javax.sql.DataSource;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;

import in.nareshit.raghu.listner.MyDataListner;
import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.processor.ProductProcessor;

@EnableBatchProcessing
@Configuration
public class BatchConfig {@Bean
public DataSource dataSource() {
    DriverManagerDataSource ds = new DriverManagerDataSource();
    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
    ds.setUrl("jdbc:mysql://localhost:3306/boot7pm");
    ds.setUsername("root");
    ds.setPassword("root");
    return ds;
}

@Bean
public ItemReader<Product> reader() {
    FlatFileItemReader<Product> reader = new FlatFileItemReader<>();
    reader.setResource(new ClassPathResource("products.csv"));
    reader.setLineMapper(new DefaultLineMapper<>() {{
        setLineTokenizer(new DelimitedLineTokenizer() {{
            setDelimiter(",");
            setNames("prodId", "prodCode", "prodCost");
        }});
        setFieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
            setTargetType(Product.class);
        }});
    }});
    return reader;
}

@Bean
public ItemProcessor<Product, Product> processor() {
    return new ProductProcessor();
}

@Bean
public ItemWriter<Product> writer(DataSource dataSource) {
    JdbcBatchItemWriter<Product> writer = new JdbcBatchItemWriter<>();
    writer.setDataSource(dataSource);
    writer.setSql("INSERT INTO PRODUCTS(PID, PCODE, PCOST, PDISC, PGST) VALUES(:prodId, :prodCode, :prodCost, :prodDisc, :prodGst)");
    writer.setItemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>());
    return writer;
}

@Bean
public Step stepA(JobRepository jobRepository,
                  PlatformTransactionManager transactionManager,
                  ItemReader<Product> reader,
                  ItemProcessor<Product, Product> processor,
                  ItemWriter<Product> writer) {
    return new StepBuilder("stepA", jobRepository)
            .<Product, Product>chunk(3, transactionManager)
            .reader(reader)
            .processor(processor)
            .writer(writer)
            .build();
}

@Bean
public JobExecutionListener listener() {
    return new MyDataListner();
}

@Bean
public Job jobA(JobRepository jobRepository, JobExecutionListener listener, Step stepA) {
    return new JobBuilder("jobA", jobRepository)
            .listener(listener)
            .incrementer(new RunIdIncrementer())
            .start(stepA)
            .build();
}}
