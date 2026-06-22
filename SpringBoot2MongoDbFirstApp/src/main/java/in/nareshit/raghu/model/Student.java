package in.nareshit.raghu.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@Document //map with collection document
public class Student {
    @Id
	private String id;
	
    @NonNull
	private Integer sid;
    @NonNull
	private String sname;
    @NonNull
	private Double sfee;
}
