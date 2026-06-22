package in.nareshit.raghu.listner;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class MyDataListner implements JobExecutionListener{
	private long StartTime;
	
	@Override
	public void beforeJob(JobExecution je) {
		StartTime = System.currentTimeMillis();
		System.out.println("Batch Processing started "+ je.getStatus());
	}
	
	@Override
	public void afterJob(JobExecution je) {
		System.out.println("Batch Processing Ending "+ je.getStatus());
		long endTime = System.currentTimeMillis();
		System.out.println("Time Taken to finish task "+ (endTime - StartTime));
	}
}
