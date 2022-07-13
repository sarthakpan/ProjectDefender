package first.model;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "Conversions")
public class Conversions {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;
	@PropertyName("lookupName")
	private String lookupName;
	@PropertyName("convertFrom")
	private String convertFrom;
	@PropertyName("convertTo")
	private String convertTo;
	@PropertyName("multiplyBy")
	private String multiplyBy;
	@PropertyName("units")
	private String units;
	@PropertyName("unitType")
	private String unitType;

	public Conversions() {

	}

	public String getId() {
		return id;
	}

	public String getLookupName() {
		return lookupName;
	}

	public String getConvertFrom() {
		return convertFrom;
	}

	public String getConvertTo() {
		return convertTo;
	}

	public String getMultiplyBy() {
		return multiplyBy;
	}

	public String getUnits() {
		return units;
	}

	public String getUnitType() {
		return unitType;
	}

	@Override
	public String toString() {
		return lookupName + " $$ " + convertFrom + " $$ " + convertTo + " $$ " + multiplyBy + " $$ " + units + " $$ "
				+ unitType;
	}

}
