package first.model;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "business")
public class Business {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;
	@PropertyName("companyId")
	private String companyId;
	@PropertyName("inventoryData")
	private List<InventoryData> inventoryData;
	@PropertyName("facilityInformation")
	private List<FacilityInformation> facilityInformation;
	@PropertyName("customEmissionFactors")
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

		@PropertyName("id")
		private String id;
		@PropertyName("inventoryYear")
		private String inventoryYear;
		@PropertyName("startDate")
		private String startDate;
		@PropertyName("endDate")
		private String endDate;
		@PropertyName("exclusions")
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

		@PropertyName("id")
		private String id;
		@PropertyName("facilityID")
		private String facilityID;
		@PropertyName("facilityInfo")
		private String facilityInfo;
		@PropertyName("locationCity")
		private String locationCity;
		@PropertyName("locationCountry")
		private String locationCountry;
		@PropertyName("gridRegion")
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

		@PropertyName("id")
		private String id;
		@PropertyName("name")
		private String name;
		@PropertyName("scope")
		private String scope;
		@PropertyName("activityType")
		private String activityType;
		@PropertyName("source")
		private String source;
		@PropertyName("fossilCo2")
		private String fossilCo2;
		@PropertyName("ch4")
		private String ch4;
		@PropertyName("n2o")
		private String n2o;
		@PropertyName("biofuelCo2")
		private String biofuelCo2;
		@PropertyName("co2e")
		private String co2e;
		@PropertyName("numeratorUnit")
		private String numeratorUnit;
		@PropertyName("denominatorUnit")
		private String denominatorUnit;
		@PropertyName("notes")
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
