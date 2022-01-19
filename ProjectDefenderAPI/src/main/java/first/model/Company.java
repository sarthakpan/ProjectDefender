package first.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

@Document(collection = "Company")
public class Company {
	@JsonSerialize(using = ToStringSerializer.class)
	@Id
	private String id;
	@Field("name")
	private String name;

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Company() {
	}
}
