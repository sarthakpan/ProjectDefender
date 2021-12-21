package first.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

@Document(collection = "Conversions")
public class Conversions {
	@JsonSerialize(using = ToStringSerializer.class)
	@Id
	private String id;
	@Field("lookupName")
	private String lookupName;
	@Field("convertFrom")
	private String convertFrom;
	@Field("convertTo")
	private String convertTo;
	@Field("multiplyBy")
	private String multiplyBy;
	@Field("units")
	private String units;
	@Field("unitType")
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
