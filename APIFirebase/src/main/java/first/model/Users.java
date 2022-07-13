package first.model;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "users")
public class Users {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	String id;

	@PropertyName("name")
	private String name;
	@PropertyName("companyName")
	private String companyName;
	@PropertyName("parentCompanyName")
	private String parentCompanyName;
	@PropertyName("companyId")
	private String companyId;
	@PropertyName("emailId")
	private String emailId;
	@PropertyName("phoneNumber")
	private String phoneNumber;
	@PropertyName("password")
	private String password;
	@PropertyName("role")
	private String role;

	public Users() {

	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getParentCompanyName() {
		return parentCompanyName;
	}

	public void setParentCompanyName(String parentCompanyName) {
		this.parentCompanyName = parentCompanyName;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}