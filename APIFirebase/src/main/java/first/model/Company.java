package first.model;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "company")
public class Company {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;
	@PropertyName("name")
	private String name;
	@PropertyName("parentCompanyName")
	private String parentCompanyName;

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getParentCompanyName() {
		return parentCompanyName;
	}

	public Company() {
	}
}
