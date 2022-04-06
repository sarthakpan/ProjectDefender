package first.model;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

@Document(collection = "Business")
public class Business {
	@JsonSerialize(using = ToStringSerializer.class)
	@Id
	private String id;
	@Field("companyId")
	private String companyId;
	@Field("inventoryData")
	private List<InventoryData> inventoryData;
	@Field("facilityInformation")
	private List<FacilityInformation> facilityInformation;
	@Field("customEmissionFactors")
	private List<CustomEmissionFactors> customEmissionFactors;

	public Business() {

	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public List<InventoryData> getInventoryData() {
		return inventoryData;
	}

	public void setInventoryData(List<InventoryData> inventoryData) {
		this.inventoryData = inventoryData;
	}

	public List<FacilityInformation> getFacilityInformation() {
		return facilityInformation;
	}

	public void setFacilityInformation(List<FacilityInformation> facilityInformation) {
		this.facilityInformation = facilityInformation;
	}

	public List<CustomEmissionFactors> getCustomEmissionFactors() {
		return customEmissionFactors;
	}

	public void setCustomEmissionFactors(List<CustomEmissionFactors> customEmissionFactors) {
		this.customEmissionFactors = customEmissionFactors;
	}

	public static class InventoryData {

		@Field("id")
		private String id;
		@Field("inventoryYear")
		private String inventoryYear;
		@Field("startDate")
		private String startDate;
		@Field("endDate")
		private String endDate;
		@Field("exclusions")
		private String exclusions;

		public InventoryData() {
			id = new ObjectId().toString();
		}

		public InventoryData(String inventoryYear, String startDate, String endDate, String exclusions) {
			super();
			this.inventoryYear = inventoryYear;
			this.startDate = startDate;
			this.endDate = endDate;
			this.exclusions = exclusions;
		}

		public String getId() {
			return id;
		}

		public String getInventoryYear() {
			return inventoryYear;
		}

		public void setInventoryYear(String inventoryYear) {
			this.inventoryYear = inventoryYear;
		}

		public String getStartDate() {
			return startDate;
		}

		public void setStartDate(String startDate) {
			this.startDate = startDate;
		}

		public String getEndDate() {
			return endDate;
		}

		public void setEndDate(String endDate) {
			this.endDate = endDate;
		}

		public String getExclusions() {
			return exclusions;
		}

		public void setExclusions(String exclusions) {
			this.exclusions = exclusions;
		}

	}

	public static class FacilityInformation {

		@Field("id")
		private String id;
		@Field("facilityID")
		private String facilityID;
		@Field("facilityInfo")
		private String facilityInfo;
		@Field("locationCity")
		private String locationCity;
		@Field("locationCountry")
		private String locationCountry;
		@Field("gridRegion")
		private String gridRegion;

		public FacilityInformation() {
			id = new ObjectId().toString();
		}

		public FacilityInformation(String facilityID, String facilityInfo, String locationCity, String locationCountry,
				String gridRegion) {
			super();
			this.facilityID = facilityID;
			this.facilityInfo = facilityInfo;
			this.locationCity = locationCity;
			this.locationCountry = locationCountry;
			this.gridRegion = gridRegion;
		}

		public String getId() {
			return id;
		}

		public String getFacilityID() {
			return facilityID;
		}

		public void setFacilityID(String facilityID) {
			this.facilityID = facilityID;
		}

		public String getFacilityInfo() {
			return facilityInfo;
		}

		public void setFacilityInfo(String facilityInfo) {
			this.facilityInfo = facilityInfo;
		}

		public String getLocationCity() {
			return locationCity;
		}

		public void setLocationCity(String locationCity) {
			this.locationCity = locationCity;
		}

		public String getLocationCountry() {
			return locationCountry;
		}

		public void setLocationCountry(String locationCountry) {
			this.locationCountry = locationCountry;
		}

		public String getGridRegion() {
			return gridRegion;
		}

		public void setGridRegion(String gridRegion) {
			this.gridRegion = gridRegion;
		}

	}

	public static class CustomEmissionFactors {

		@Field("id")
		private String id;
		@Field("name")
		private String name;
		@Field("scope")
		private String scope;
		@Field("activityType")
		private String activityType;
		@Field("source")
		private String source;
		@Field("fossilCo2")
		private String fossilCo2;
		@Field("ch4")
		private String ch4;
		@Field("n2o")
		private String n2o;
		@Field("biofuelCo2")
		private String biofuelCo2;
		@Field("co2e")
		private String co2e;
		@Field("numeratorUnit")
		private String numeratorUnit;
		@Field("denominatorUnit")
		private String denominatorUnit;
		@Field("notes")
		private String notes;

		public CustomEmissionFactors() {
			id = new ObjectId().toString();
		}

		public CustomEmissionFactors(String name, String scope, String activityType, String source, String fossilCo2,
				String ch4, String n2o, String biofuelCo2, String co2e, String numeratorUnit, String denominatorUnit,
				String notes) {
			super();
			this.name = name;
			this.scope = scope;
			this.activityType = activityType;
			this.source = source;
			this.fossilCo2 = fossilCo2;
			this.ch4 = ch4;
			this.n2o = n2o;
			this.biofuelCo2 = biofuelCo2;
			this.co2e = co2e;
			this.numeratorUnit = numeratorUnit;
			this.denominatorUnit = denominatorUnit;
			this.notes = notes;
		}

		public String getId() {
			return id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getScope() {
			return scope;
		}

		public void setScope(String scope) {
			this.scope = scope;
		}

		public String getActivityType() {
			return activityType;
		}

		public void setActivityType(String activityType) {
			this.activityType = activityType;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}

		public String getFossilCo2() {
			return fossilCo2;
		}

		public void setFossilCo2(String fossilCo2) {
			this.fossilCo2 = fossilCo2;
		}

		public String getCh4() {
			return ch4;
		}

		public void setCh4(String ch4) {
			this.ch4 = ch4;
		}

		public String getN2o() {
			return n2o;
		}

		public void setN2o(String n2o) {
			this.n2o = n2o;
		}

		public String getBiofuelCo2() {
			return biofuelCo2;
		}

		public void setBiofuelCo2(String biofuelCo2) {
			this.biofuelCo2 = biofuelCo2;
		}

		public String getCo2e() {
			return co2e;
		}

		public void setCo2e(String co2e) {
			this.co2e = co2e;
		}

		public String getNumeratorUnit() {
			return numeratorUnit;
		}

		public void setNumeratorUnit(String numeratorUnit) {
			this.numeratorUnit = numeratorUnit;
		}

		public String getDenominatorUnit() {
			return denominatorUnit;
		}

		public void setDenominatorUnit(String denominatorUnit) {
			this.denominatorUnit = denominatorUnit;
		}

		public String getNotes() {
			return notes;
		}

		public void setNotes(String notes) {
			this.notes = notes;
		}

		@Override
		public String toString() {
			return name + " $$ " + scope + " $$ " + activityType + " $$ " + source + " $$ " + fossilCo2 + " $$ " + ch4
					+ " $$ " + n2o + " $$ " + biofuelCo2 + " $$ " + co2e + " $$ " + numeratorUnit + " $$ "
					+ denominatorUnit + " $$ " + notes;
		}

	}

}
