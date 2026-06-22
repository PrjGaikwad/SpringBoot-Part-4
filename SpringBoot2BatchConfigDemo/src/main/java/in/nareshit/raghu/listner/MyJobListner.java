package in.nareshit.raghu.listner;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class MyJobListner implements JobExecutionListener{

	@Override
	public void beforeJob(JobExecution jobExecution) {
		JobExecutionListener.super.beforeJob(jobExecution);
		System.out.println("Before Starting Job");
	}
	
	@Override
	public void afterJob(JobExecution jobExecution) {
		JobExecutionListener.super.afterJob(jobExecution);
		System.out.println("After finishing Job");
	}

}
