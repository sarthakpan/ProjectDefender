package first.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "scopeUserData")
public class ScopeUserData {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;
	@PropertyName("userId")
	private String userId;
	@PropertyName("companyId")
	private String companyId;
	@PropertyName("parentCompanyName")
	private String parentCompanyName;
	@PropertyName("timestamp")
	private String timestamp;
	@PropertyName("nameOfCreator")
	private String nameOfCreator;
	@PropertyName("year")
	private String year;
	@PropertyName("dataset")
	private String dataset;
	@PropertyName("facilityName")
	private String facilityName;
	@PropertyName("stationaryCombustion")
	private List<StationaryCombustionUD> stationaryCombustion;
	@PropertyName("mobileCombustion")
	private List<MobileCombustionUD> mobileCombustion;
	@PropertyName("refrigerants")
	private List<RefrigerantsUD> refrigerants;
	@PropertyName("purchasedElectricity")
	private List<PurchasedElectricityUD> purchasedElectricity;
	@PropertyName("transportation")
	private List<TransportUD> transportation;
	@PropertyName("status")
	private String status;
	@PropertyName("message")
	private String message = "";

	public ScopeUserData() {

	}

	public ScopeUserData(String userId, String companyId, String parentCompanyName, String timestamp,
			String nameOfCreator, String year, String dataset, String facilityName,
			List<StationaryCombustionUD> stationaryCombustion, List<MobileCombustionUD> mobileCombustion,
			List<RefrigerantsUD> refrigerants, List<PurchasedElectricityUD> purchasedElectricity,
			List<TransportUD> transportation, String status, String message) {
		super();
		this.userId = userId;
		this.companyId = companyId;
		this.parentCompanyName = parentCompanyName;
		this.timestamp = timestamp;
		this.nameOfCreator = nameOfCreator;
		this.year = year;
		this.dataset = dataset;
		this.facilityName = facilityName;
		this.stationaryCombustion = stationaryCombustion;
		this.mobileCombustion = mobileCombustion;
		this.refrigerants = refrigerants;
		this.purchasedElectricity = purchasedElectricity;
		this.transportation = transportation;
		this.status = status;
		this.message = message;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getParentCompanyName() {
		return parentCompanyName;
	}

	public void setParentCompanyName(String parentCompanyName) {
		this.parentCompanyName = parentCompanyName;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public String getNameOfCreator() {
		return nameOfCreator;
	}

	public void setNameOfCreator(String nameOfCreator) {
		this.nameOfCreator = nameOfCreator;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getDataset() {
		return dataset;
	}

	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

	public String getFacilityName() {
		return facilityName;
	}

	public void setFacilityName(String facilityName) {
		this.facilityName = facilityName;
	}

	public List<StationaryCombustionUD> getStationaryCombustion() {
		return stationaryCombustion;
	}

	public void setStationaryCombustion(List<StationaryCombustionUD> stationaryCombustion) {
		this.stationaryCombustion = stationaryCombustion;
	}

	public List<MobileCombustionUD> getMobileCombustion() {
		return mobileCombustion;
	}

	public void setMobileCombustion(List<MobileCombustionUD> mobileCombustion) {
		this.mobileCombustion = mobileCombustion;
	}

	public List<RefrigerantsUD> getRefrigerants() {
		return refrigerants;
	}

	public void setRefrigerants(List<RefrigerantsUD> refrigerants) {
		this.refrigerants = refrigerants;
	}

	public List<PurchasedElectricityUD> getPurchasedElectricity() {
		return purchasedElectricity;
	}

	public void setPurchasedElectricity(List<PurchasedElectricityUD> purchasedElectricity) {
		this.purchasedElectricity = purchasedElectricity;
	}

	public List<TransportUD> getTransportation() {
		return transportation;
	}

	public void setTransportation(ArrayList<TransportUD> transportation) {
		this.transportation = transportation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public static class StationaryCombustionUD {

		@PropertyName("customEF")
		private Boolean customEF = false;
		@PropertyName("fuel")
		private String fuel = "";
		@PropertyName("amtFuel")
		private String amtFuel = "0";
		@PropertyName("units")
		private String units = "";
		@PropertyName("co2")
		private String co2 = "0";
		@PropertyName("ch4")
		private String ch4 = "0";
		@PropertyName("n2o")
		private String n2o = "0";
		@PropertyName("co2e")
		private String co2e = "0";
		@PropertyName("biofuelCo2")
		private String biofuelCo2 = "0";
		@PropertyName("efCo2e")
		private String efCo2e = "0";

		public StationaryCombustionUD() {

		}

		public StationaryCombustionUD(Boolean customEF, String fuel, String amtFuel, String units, String co2,
				String ch4, String n2o, String co2e, String biofuelCo2, String efCo2e) {
			this.customEF = customEF;
			this.fuel = fuel;
			this.amtFuel = amtFuel;
			this.units = units;
			this.co2 = co2;
			this.ch4 = ch4;
			this.n2o = n2o;
			this.co2e = co2e;
			this.biofuelCo2 = biofuelCo2;
			this.efCo2e = efCo2e;
		}

		public Boolean getCustomEF() {
			return customEF;
		}

		public void setCustomEF(Boolean customEF) {
			this.customEF = customEF;
		}

		public String getFuel() {
			return fuel;
		}

		public void setFuel(String fuel) {
			this.fuel = fuel;
		}

		public String getAmtFuel() {
			return amtFuel;
		}

		public void setAmtFuel(String amtFuel) {
			this.amtFuel = amtFuel;
		}

		public String getUnits() {
			return units;
		}

		public void setUnits(String units) {
			this.units = units;
		}

		public String getCo2() {
			return co2;
		}

		public void setCo2(String co2) {
			this.co2 = co2;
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

		public String getCo2e() {
			return co2e;
		}

		public void setCo2e(String co2e) {
			this.co2e = co2e;
		}

		public String getBiofuelCo2() {
			return biofuelCo2;
		}

		public void setBiofuelCo2(String biofuelCo2) {
			this.biofuelCo2 = biofuelCo2;
		}

		public String getEfCo2e() {
			return efCo2e;
		}

		public void setEfCo2e(String efCo2e) {
			this.efCo2e = efCo2e;
		}

		@Override
		public String toString() {
			return customEF + " $$ " + fuel + " $$ " + amtFuel + " $$ " + units + " $$ " + co2 + " $$ " + ch4 + " $$ "
					+ n2o + " $$ " + co2e + " $$ " + biofuelCo2 + " $$ " + efCo2e;
		}

	}

	public static class MobileCombustionUD {
		@PropertyName("actType")
		private String actType = "";
		@PropertyName("fuelSource")
		private String fuelSource = "";
		@PropertyName("vehicleType")
		private String vehicleType = "";
		@PropertyName("actAmt")
		private String actAmt = "0";
		@PropertyName("unit")
		private String unit = "";
		@PropertyName("co2")
		private String co2 = "0";
		@PropertyName("ch4")
		private String ch4 = "0";
		@PropertyName("n2o")
		private String n2o = "0";
		@PropertyName("co2e")
		private String co2e = "0";
		@PropertyName("biofuelCo2")
		private String biofuelCo2 = "0";
		@PropertyName("efCo2e")
		private String efCo2e = "0";
		@PropertyName("description")
		private String description = "";

		public MobileCombustionUD() {

		}

		public MobileCombustionUD(String description, String actType, String fuelSource, String vehicleType,
				String actAmt, String unit, String co2, String ch4, String n2o, String co2e, String biofuelCo2,
				String efCo2e) {
			this.description = description;
			this.actType = actType;
			this.fuelSource = fuelSource;
			this.vehicleType = vehicleType;
			this.actAmt = actAmt;
			this.unit = unit;
			this.co2 = co2;
			this.ch4 = ch4;
			this.n2o = n2o;
			this.co2e = co2e;
			this.biofuelCo2 = biofuelCo2;
			this.efCo2e = efCo2e;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getActType() {
			return actType;
		}

		public void setActType(String actType) {
			this.actType = actType;
		}

		public String getFuelSource() {
			return fuelSource;
		}

		public void setFuelSource(String fuelSource) {
			this.fuelSource = fuelSource;
		}

		public String getVehicleType() {
			return vehicleType;
		}

		public void setVehicleType(String vehicleType) {
			this.vehicleType = vehicleType;
		}

		public String getActAmt() {
			return actAmt;
		}

		public void setActAmt(String actAmt) {
			this.actAmt = actAmt;
		}

		public String getUnit() {
			return unit;
		}

		public void setUnit(String unit) {
			this.unit = unit;
		}

		public String getCo2() {
			return co2;
		}

		public void setCo2(String co2) {
			this.co2 = co2;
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

		public String getCo2e() {
			return co2e;
		}

		public void setCo2e(String co2e) {
			this.co2e = co2e;
		}

		public String getBiofuelCo2() {
			return biofuelCo2;
		}

		public void setBiofuelCo2(String biofuelCo2) {
			this.biofuelCo2 = biofuelCo2;
		}

		public String getEfCo2e() {
			return efCo2e;
		}

		public void setEfCo2e(String efCo2e) {
			this.efCo2e = efCo2e;
		}

		@Override
		public String toString() {
			return actType + " $$ " + fuelSource + " $$ " + vehicleType + " $$ " + actAmt + " $$ " + unit + " $$ " + co2
					+ " $$ " + ch4 + " $$ " + n2o + " $$ " + co2e + " $$ " + biofuelCo2 + " $$ " + efCo2e + " $$ "
					+ description;
		}

	}

	public static class RefrigerantsUD {
		@PropertyName("typeACandRefEquip")
		private String typeACandRefEquip = "0";
		@PropertyName("refUsed")
		private String refUsed = "";
		@PropertyName("refInvtryBgnYear")
		private String refInvtryBgnYear = "0";
		@PropertyName("refInvtryEndYear")
		private String refInvtryEndYear = "0";
		@PropertyName("refPurchased")
		private String refPurchased = "0";
		@PropertyName("refReturnedByUsers")
		private String refReturnedByUsers = "0";
		@PropertyName("refReturnedRecycling")
		private String refReturnedRecycling = "0";
		@PropertyName("refChargedEquipment")
		private String refChargedEquipment = "0";
		@PropertyName("refDelivered")
		private String refDelivered = "0";
		@PropertyName("refReturnedProducers")
		private String refReturnedProducers = "0";
		@PropertyName("refSentRecycling")
		private String refSentRecycling = "0";
		@PropertyName("refSentDestruction")
		private String refSentDestruction = "0";
		@PropertyName("co2Equivalent")
		private String co2Equivalent = "0";
		@PropertyName("nameplateCap")
		private String nameplateCap = "0";
		@PropertyName("particalCharge")
		private String particalCharge = "0";
		@PropertyName("fullCharge")
		private String fullCharge = "0";
		@PropertyName("refChargedEquipmentZ")
		private String refChargedEquipmentZ = "0";

		public RefrigerantsUD() {

		}

		public RefrigerantsUD(String typeACandRefEquip, String refUsed, String refInvtryBgnYear,
				String refInvtryEndYear, String refPurchased, String refReturnedByUsers, String refReturnedRecycling,
				String refChargedEquipment, String refDelivered, String refReturnedProducers, String refSentRecycling,
				String refSentDestruction, String co2Equivalent, String nameplateCap, String particalCharge,
				String fullCharge, String refChargedEquipmentZ) {
			this.typeACandRefEquip = typeACandRefEquip;
			this.refUsed = refUsed;
			this.refInvtryBgnYear = refInvtryBgnYear;
			this.refInvtryEndYear = refInvtryEndYear;
			this.refPurchased = refPurchased;
			this.refReturnedByUsers = refReturnedByUsers;
			this.refReturnedRecycling = refReturnedRecycling;
			this.refChargedEquipment = refChargedEquipment;
			this.refDelivered = refDelivered;
			this.refReturnedProducers = refReturnedProducers;
			this.refSentRecycling = refSentRecycling;
			this.refSentDestruction = refSentDestruction;
			this.co2Equivalent = co2Equivalent;
			this.nameplateCap = nameplateCap;
			this.particalCharge = particalCharge;
			this.fullCharge = fullCharge;
			this.refChargedEquipmentZ = refChargedEquipmentZ;
		}

		public String getTypeACandRefEquip() {
			return typeACandRefEquip;
		}

		public void setTypeACandRefEquip(String typeACandRefEquip) {
			this.typeACandRefEquip = typeACandRefEquip;
		}

		public String getRefUsed() {
			return refUsed;
		}

		public void setRefUsed(String refUsed) {
			this.refUsed = refUsed;
		}

		public String getRefInvtryBgnYear() {
			return refInvtryBgnYear;
		}

		public void setRefInvtryBgnYear(String refInvtryBgnYear) {
			this.refInvtryBgnYear = refInvtryBgnYear;
		}

		public String getRefInvtryEndYear() {
			return refInvtryEndYear;
		}

		public void setRefInvtryEndYear(String refInvtryEndYear) {
			this.refInvtryEndYear = refInvtryEndYear;
		}

		public String getRefPurchased() {
			return refPurchased;
		}

		public void setRefPurchased(String refPurchased) {
			this.refPurchased = refPurchased;
		}

		public String getRefReturnedByUsers() {
			return refReturnedByUsers;
		}

		public void setRefReturnedByUsers(String refReturnedByUsers) {
			this.refReturnedByUsers = refReturnedByUsers;
		}

		public String getRefReturnedRecycling() {
			return refReturnedRecycling;
		}

		public void setRefReturnedRecycling(String refReturnedRecycling) {
			this.refReturnedRecycling = refReturnedRecycling;
		}

		public String getRefChargedEquipment() {
			return refChargedEquipment;
		}

		public void setRefChargedEquipment(String refChargedEquipment) {
			this.refChargedEquipment = refChargedEquipment;
		}

		public String getRefDelivered() {
			return refDelivered;
		}

		public void setRefDelivered(String refDelivered) {
			this.refDelivered = refDelivered;
		}

		public String getRefReturnedProducers() {
			return refReturnedProducers;
		}

		public void setRefReturnedProducers(String refReturnedProducers) {
			this.refReturnedProducers = refReturnedProducers;
		}

		public String getRefSentRecycling() {
			return refSentRecycling;
		}

		public void setRefSentRecycling(String refSentRecycling) {
			this.refSentRecycling = refSentRecycling;
		}

		public String getRefSentDestruction() {
			return refSentDestruction;
		}

		public void setRefSentDestruction(String refSentDestruction) {
			this.refSentDestruction = refSentDestruction;
		}

		public String getCo2Equivalent() {
			return co2Equivalent;
		}

		public void setCo2Equivalent(String co2Equivalent) {
			this.co2Equivalent = co2Equivalent;
		}

		public String getNameplateCap() {
			return nameplateCap;
		}

		public void setNameplateCap(String nameplateCap) {
			this.nameplateCap = nameplateCap;
		}

		public String getParticalCharge() {
			return particalCharge;
		}

		public void setParticalCharge(String particalCharge) {
			this.particalCharge = particalCharge;
		}

		public String getFullCharge() {
			return fullCharge;
		}

		public void setFullCharge(String fullCharge) {
			this.fullCharge = fullCharge;
		}

		public String getRefChargedEquipmentZ() {
			return refChargedEquipmentZ;
		}

		public void setRefChargedEquipmentZ(String refChargedEquipmentZ) {
			this.refChargedEquipmentZ = refChargedEquipmentZ;
		}

		@Override
		public String toString() {
			return typeACandRefEquip + " $$ " + refUsed + " $$ " + refInvtryBgnYear + " $$ " + refInvtryEndYear + " $$ "
					+ refPurchased + " $$ " + refReturnedByUsers + " $$ " + refReturnedRecycling + " $$ "
					+ refChargedEquipment + " $$ " + refDelivered + " $$ " + refReturnedProducers + " $$ "
					+ refSentRecycling + " $$ " + refSentDestruction + " $$ " + co2Equivalent + " $$ " + nameplateCap
					+ " $$ " + particalCharge + " $$ " + fullCharge + " $$ " + refChargedEquipmentZ;
		}

	}

	public static class PurchasedElectricityUD {

		@PropertyName("amtElecConsumption")
		private String amtElecConsumption = "0";
		@PropertyName("units")
		private String units = "";
		@PropertyName("calcAppr")
		private String calcAppr = "";
		@PropertyName("typeEF")
		private String typeEF = "";
		@PropertyName("customEF")
		private String customEF = "";
		@PropertyName("co2")
		private String co2 = "0";
		@PropertyName("ch4")
		private String ch4 = "0";
		@PropertyName("n2o")
		private String n2o = "0";
		@PropertyName("co2e")
		private String co2e = "0";
		@PropertyName("efCo2e")
		private String efCo2e = "0";

		public PurchasedElectricityUD() {

		}

		public PurchasedElectricityUD(String amtElecConsumption, String units, String calcAppr, String typeEF,
				String customEF, String co2, String ch4, String n2o, String co2e, String efCo2e) {
			this.amtElecConsumption = amtElecConsumption;
			this.units = units;
			this.calcAppr = calcAppr;
			this.typeEF = typeEF;
			this.customEF = customEF;
			this.co2 = co2;
			this.ch4 = ch4;
			this.n2o = n2o;
			this.co2e = co2e;
			this.efCo2e = efCo2e;
		}

		public String getAmtElecConsumption() {
			return amtElecConsumption;
		}

		public void setAmtElecConsumption(String amtElecConsumption) {
			this.amtElecConsumption = amtElecConsumption;
		}

		public String getUnits() {
			return units;
		}

		public void setUnits(String units) {
			this.units = units;
		}

		public String getCalcAppr() {
			return calcAppr;
		}

		public void setCalcAppr(String calcAppr) {
			this.calcAppr = calcAppr;
		}

		public String getTypeEF() {
			return typeEF;
		}

		public void setTypeEF(String typeEF) {
			this.typeEF = typeEF;
		}

		public String getCustomEF() {
			return customEF;
		}

		public void setCustomEF(String customEF) {
			this.customEF = customEF;
		}

		public String getCo2() {
			return co2;
		}

		public void setCo2(String co2) {
			this.co2 = co2;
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

		public String getCo2e() {
			return co2e;
		}

		public void setCo2e(String co2e) {
			this.co2e = co2e;
		}

		public String getEfCo2e() {
			return efCo2e;
		}

		public void setEfCo2e(String efCo2e) {
			this.efCo2e = efCo2e;
		}

		@Override
		public String toString() {
			return amtElecConsumption + " $$ " + units + " $$ " + calcAppr + " $$ " + typeEF + " $$ " + customEF
					+ " $$ " + co2 + " $$ " + ch4 + " $$ " + n2o + " $$ " + co2e + " $$ " + efCo2e;
		}

	}

	public static class TransportUD {

		@PropertyName("description")
		private String description = "";
		@PropertyName("category")
		private String category = "";
		@PropertyName("efDataset")
		private String efDataset = "";
		@PropertyName("modeTransport")
		private String modeTransport = "";
		@PropertyName("activityType")
		private String activityType = "";
		@PropertyName("vehicleType")
		private String vehicleType = "";
		@PropertyName("amtRyc")
		private String amtRyc = "0";
		@PropertyName("amtLfl")
		private String amtLfl = "0";
		@PropertyName("amtComb")
		private String amtComb = "0";
		@PropertyName("amtComp")
		private String amtComp = "0";
		@PropertyName("amtADd")
		private String amtADd = "0";
		@PropertyName("amtADw")
		private String amtADw = "0";
		@PropertyName("amtActType")
		private String amtActType = "0";
		@PropertyName("unit")
		private String unit = "";
		@PropertyName("options1")
		private String options1 = "";
		@PropertyName("options2")
		private String options2 = "";
		@PropertyName("options3")
		private String options3 = "";
		@PropertyName("options1F")
		private String options1F = "";
		@PropertyName("options2F")
		private String options2F = "";
		@PropertyName("leasedSpace")
		private String leasedSpace = "";
		@PropertyName("leasedSpaceCo2")
		private String leasedSpaceCo2 = "";
		@PropertyName("leasedSpaceNh4")
		private String leasedSpaceNh4 = "";
		@PropertyName("leasedSpaceN2o")
		private String leasedSpaceN2o = "";
		@PropertyName("lessorS1Co2")
		private String lessorS1Co2 = "";
		@PropertyName("lessorS2Co2")
		private String lessorS2Co2 = "";
		@PropertyName("franchisorSpace")
		private String franchisorSpace = "";
		@PropertyName("franchiseeSpace")
		private String franchiseeSpace = "";
		@PropertyName("franchiseeCo2")
		private String franchiseeCo2 = "";
		@PropertyName("franchiseeNh4")
		private String franchiseeNh4 = "";
		@PropertyName("franchiseeN2o")
		private String franchiseeN2o = "";
		@PropertyName("franchiseeS1Co2")
		private String franchiseeS1Co2 = "";
		@PropertyName("franchiseeS1Co2Percentage")
		private String franchiseeS1Co2Percentage = "";
		@PropertyName("franchiseeS2Co2")
		private String franchiseeS2Co2 = "";
		@PropertyName("franchiseeS2Co2Percentage")
		private String franchiseeS2Co2Percentage = "";
		@PropertyName("franchiseeS3Co2")
		private String franchiseeS3Co2 = "";
		@PropertyName("franchiseeS3Co2Percentage")
		private String franchiseeS3Co2Percentage = "";
		@PropertyName("customEFSc")
		private Boolean customEFSc;
		@PropertyName("fuelSc")
		private String fuelSc = "";
		@PropertyName("amtFuelSc")
		private String amtFuelSc = "";
		@PropertyName("unitsSc")
		private String unitsSc = "";
		@PropertyName("calcApprSc")
		private String calcApprSc = "";
		@PropertyName("actTypeMc")
		private String actTypeMc = "";
		@PropertyName("fuelSourceMc")
		private String fuelSourceMc = "";
		@PropertyName("vehicleTypeMc")
		private String vehicleTypeMc = "";
		@PropertyName("actAmtMc")
		private String actAmtMc = "";
		@PropertyName("unitMc")
		private String unitMc = "";
		@PropertyName("refUsedR")
		private String refUsedR = "";
		@PropertyName("typeACandRefEquipR")
		private String typeACandRefEquipR = "";
		@PropertyName("refInvtryBgnYearR")
		private String refInvtryBgnYearR = "";
		@PropertyName("refInvtryEndYearR")
		private String refInvtryEndYearR = "";
		@PropertyName("refPurchasedR")
		private String refPurchasedR = "";
		@PropertyName("refReturnedByUsersR")
		private String refReturnedByUsersR = "";
		@PropertyName("refReturnedRecyclingR")
		private String refReturnedRecyclingR = "";
		@PropertyName("refChargedEquipmentR")
		private String refChargedEquipmentR = "";
		@PropertyName("refDeliveredR")
		private String refDeliveredR = "";
		@PropertyName("refReturnedProducersR")
		private String refReturnedProducersR = "";
		@PropertyName("refSentRecyclingR")
		private String refSentRecyclingR = "";
		@PropertyName("refSentDestructionR")
		private String refSentDestructionR = "";
		@PropertyName("nameplateCapR")
		private String nameplateCapR = "";
		@PropertyName("particalChargeR")
		private String particalChargeR = "";
		@PropertyName("fullChargeR")
		private String fullChargeR = "";
		@PropertyName("calcApprPe")
		private String calcApprPe = "";
		@PropertyName("typeEFPe")
		private String typeEFPe = "";
		@PropertyName("customEFPe")
		private String customEFPe = "";
		@PropertyName("amtElecConsumptionPe")
		private String amtElecConsumptionPe = "";
		@PropertyName("unitsPe")
		private String unitsPe = "";
		@PropertyName("co2")
		private String co2 = "0";
		@PropertyName("ch4")
		private String ch4 = "0";
		@PropertyName("n2o")
		private String n2o = "0";
		@PropertyName("co2e")
		private String co2e = "0";
		@PropertyName("biofuelCo2")
		private String biofuelCo2 = "0";
		@PropertyName("efCo2e")
		private String efCo2e = "0";

		public TransportUD() {

		}

		public TransportUD(String description, String category, String efDataset, String modeTransport,
				String activityType, String vehicleType, String amtRyc, String amtLfl, String amtComb, String amtComp,
				String amtADd, String amtADw, String amtActType, String unit, String options1, String options2,
				String options3, String options1F, String options2F, String leasedSpace, String leasedSpaceCo2,
				String leasedSpaceNh4, String leasedSpaceN2o, String lessorS1Co2, String lessorS2Co2,
				String franchisorSpace, String franchiseeSpace, String franchiseeCo2, String franchiseeNh4,
				String franchiseeN2o, String franchiseeS1Co2, String franchiseeS1Co2Percentage, String franchiseeS2Co2,
				String franchiseeS2Co2Percentage, String franchiseeS3Co2, String franchiseeS3Co2Percentage,
				Boolean customEFSc, String fuelSc, String amtFuelSc, String unitsSc, String calcApprSc,
				String actTypeMc, String fuelSourceMc, String vehicleTypeMc, String actAmtMc, String unitMc,
				String refUsedR, String typeACandRefEquipR, String refInvtryBgnYearR, String refInvtryEndYearR,
				String refPurchasedR, String refReturnedByUsersR, String refReturnedRecyclingR,
				String refChargedEquipmentR, String refDeliveredR, String refReturnedProducersR,
				String refSentRecyclingR, String refSentDestructionR, String nameplateCapR, String particalChargeR,
				String fullChargeR, String calcApprPe, String typeEFPe, String customEFPe, String amtElecConsumptionPe,
				String unitsPe, String co2, String ch4, String n2o, String co2e, String biofuelCo2, String efCo2e) {
			this.description = description;
			this.category = category;
			this.efDataset = efDataset;
			this.modeTransport = modeTransport;
			this.activityType = activityType;
			this.vehicleType = vehicleType;
			this.amtRyc = amtRyc;
			this.amtLfl = amtLfl;
			this.amtComb = amtComb;
			this.amtComp = amtComp;
			this.amtADd = amtADd;
			this.amtADw = amtADw;
			this.amtActType = amtActType;
			this.unit = unit;
			this.options1 = options1;
			this.options2 = options2;
			this.options3 = options3;
			this.options1F = options1F;
			this.options2F = options2F;
			this.leasedSpace = leasedSpace;
			this.leasedSpaceCo2 = leasedSpaceCo2;
			this.leasedSpaceNh4 = leasedSpaceNh4;
			this.leasedSpaceN2o = leasedSpaceN2o;
			this.lessorS1Co2 = lessorS1Co2;
			this.lessorS2Co2 = lessorS2Co2;
			this.franchisorSpace = franchisorSpace;
			this.franchiseeSpace = franchiseeSpace;
			this.franchiseeCo2 = franchiseeCo2;
			this.franchiseeNh4 = franchiseeNh4;
			this.franchiseeN2o = franchiseeN2o;
			this.franchiseeS1Co2 = franchiseeS1Co2;
			this.franchiseeS1Co2Percentage = franchiseeS1Co2Percentage;
			this.franchiseeS2Co2 = franchiseeS2Co2;
			this.franchiseeS2Co2Percentage = franchiseeS2Co2Percentage;
			this.franchiseeS3Co2 = franchiseeS3Co2;
			this.franchiseeS3Co2Percentage = franchiseeS3Co2Percentage;
			this.customEFSc = customEFSc;
			this.fuelSc = fuelSc;
			this.amtFuelSc = amtFuelSc;
			this.unitsSc = unitsSc;
			this.calcApprSc = calcApprSc;
			this.actTypeMc = actTypeMc;
			this.fuelSourceMc = fuelSourceMc;
			this.vehicleTypeMc = vehicleTypeMc;
			this.actAmtMc = actAmtMc;
			this.unitMc = unitMc;
			this.refUsedR = refUsedR;
			this.typeACandRefEquipR = typeACandRefEquipR;
			this.refInvtryBgnYearR = refInvtryBgnYearR;
			this.refInvtryEndYearR = refInvtryEndYearR;
			this.refPurchasedR = refPurchasedR;
			this.refReturnedByUsersR = refReturnedByUsersR;
			this.refReturnedRecyclingR = refReturnedRecyclingR;
			this.refChargedEquipmentR = refChargedEquipmentR;
			this.refDeliveredR = refDeliveredR;
			this.refReturnedProducersR = refReturnedProducersR;
			this.refSentRecyclingR = refSentRecyclingR;
			this.refSentDestructionR = refSentDestructionR;
			this.nameplateCapR = nameplateCapR;
			this.particalChargeR = particalChargeR;
			this.fullChargeR = fullChargeR;
			this.calcApprPe = calcApprPe;
			this.typeEFPe = typeEFPe;
			this.customEFPe = customEFPe;
			this.amtElecConsumptionPe = amtElecConsumptionPe;
			this.unitsPe = unitsPe;
			this.co2 = co2;
			this.ch4 = ch4;
			this.n2o = n2o;
			this.co2e = co2e;
			this.biofuelCo2 = biofuelCo2;
			this.efCo2e = efCo2e;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public String getEfDataset() {
			return efDataset;
		}

		public void setEfDataset(String efDataset) {
			this.efDataset = efDataset;
		}

		public String getModeTransport() {
			return modeTransport;
		}

		public void setModeTransport(String modeTransport) {
			this.modeTransport = modeTransport;
		}

		public String getActivityType() {
			return activityType;
		}

		public void setActivityType(String activityType) {
			this.activityType = activityType;
		}

		public String getVehicleType() {
			return vehicleType;
		}

		public void setVehicleType(String vehicleType) {
			this.vehicleType = vehicleType;
		}

		public String getAmtRyc() {
			return amtRyc;
		}

		public void setAmtRyc(String amtRyc) {
			this.amtRyc = amtRyc;
		}

		public String getAmtLfl() {
			return amtLfl;
		}

		public void setAmtLfl(String amtLfl) {
			this.amtLfl = amtLfl;
		}

		public String getAmtComb() {
			return amtComb;
		}

		public void setAmtComb(String amtComb) {
			this.amtComb = amtComb;
		}

		public String getAmtComp() {
			return amtComp;
		}

		public void setAmtComp(String amtComp) {
			this.amtComp = amtComp;
		}

		public String getAmtADd() {
			return amtADd;
		}

		public void setAmtADd(String amtADd) {
			this.amtADd = amtADd;
		}

		public String getAmtADw() {
			return amtADw;
		}

		public void setAmtADw(String amtADw) {
			this.amtADw = amtADw;
		}

		public String getAmtActType() {
			return amtActType;
		}

		public void setAmtActType(String amtActType) {
			this.amtActType = amtActType;
		}

		public String getUnit() {
			return unit;
		}

		public void setUnit(String unit) {
			this.unit = unit;
		}

		public String getOptions1() {
			return options1;
		}

		public void setOptions1(String options1) {
			this.options1 = options1;
		}

		public String getOptions2() {
			return options2;
		}

		public void setOptions2(String options2) {
			this.options2 = options2;
		}

		public String getOptions3() {
			return options3;
		}

		public void setOptions3(String options3) {
			this.options3 = options3;
		}

		public String getLeasedSpace() {
			return leasedSpace;
		}

		public void setLeasedSpace(String leasedSpace) {
			this.leasedSpace = leasedSpace;
		}

		public String getLeasedSpaceCo2() {
			return leasedSpaceCo2;
		}

		public void setLeasedSpaceCo2(String leasedSpaceCo2) {
			this.leasedSpaceCo2 = leasedSpaceCo2;
		}

		public String getLeasedSpaceNh4() {
			return leasedSpaceNh4;
		}

		public void setLeasedSpaceNh4(String leasedSpaceNh4) {
			this.leasedSpaceNh4 = leasedSpaceNh4;
		}

		public String getLeasedSpaceN2o() {
			return leasedSpaceN2o;
		}

		public void setLeasedSpaceN2o(String leasedSpaceN2o) {
			this.leasedSpaceN2o = leasedSpaceN2o;
		}

		public String getLessorS1Co2() {
			return lessorS1Co2;
		}

		public void setLessorS1Co2(String lessorS1Co2) {
			this.lessorS1Co2 = lessorS1Co2;
		}

		public String getLessorS2Co2() {
			return lessorS2Co2;
		}

		public void setLessorS2Co2(String lessorS2Co2) {
			this.lessorS2Co2 = lessorS2Co2;
		}

		public String getOptions1F() {
			return options1F;
		}

		public void setOptions1F(String options1F) {
			this.options1F = options1F;
		}

		public String getOptions2F() {
			return options2F;
		}

		public void setOptions2F(String options2F) {
			this.options2F = options2F;
		}

		public String getFranchisorSpace() {
			return franchisorSpace;
		}

		public void setFranchisorSpace(String franchisorSpace) {
			this.franchisorSpace = franchisorSpace;
		}

		public String getFranchiseeSpace() {
			return franchiseeSpace;
		}

		public void setFranchiseeSpace(String franchiseeSpace) {
			this.franchiseeSpace = franchiseeSpace;
		}

		public String getFranchiseeCo2() {
			return franchiseeCo2;
		}

		public void setFranchiseeCo2(String franchiseeCo2) {
			this.franchiseeCo2 = franchiseeCo2;
		}

		public String getFranchiseeNh4() {
			return franchiseeNh4;
		}

		public void setFranchiseeNh4(String franchiseeNh4) {
			this.franchiseeNh4 = franchiseeNh4;
		}

		public String getFranchiseeN2o() {
			return franchiseeN2o;
		}

		public void setFranchiseeN2o(String franchiseeN2o) {
			this.franchiseeN2o = franchiseeN2o;
		}

		public String getFranchiseeS1Co2() {
			return franchiseeS1Co2;
		}

		public void setFranchiseeS1Co2(String franchiseeS1Co2) {
			this.franchiseeS1Co2 = franchiseeS1Co2;
		}

		public String getFranchiseeS1Co2Percentage() {
			return franchiseeS1Co2Percentage;
		}

		public void setFranchiseeS1Co2Percentage(String franchiseeS1Co2Percentage) {
			this.franchiseeS1Co2Percentage = franchiseeS1Co2Percentage;
		}

		public String getFranchiseeS2Co2() {
			return franchiseeS2Co2;
		}

		public void setFranchiseeS2Co2(String franchiseeS2Co2) {
			this.franchiseeS2Co2 = franchiseeS2Co2;
		}

		public String getFranchiseeS2Co2Percentage() {
			return franchiseeS2Co2Percentage;
		}

		public void setFranchiseeS2Co2Percentage(String franchiseeS2Co2Percentage) {
			this.franchiseeS2Co2Percentage = franchiseeS2Co2Percentage;
		}

		public String getFranchiseeS3Co2() {
			return franchiseeS3Co2;
		}

		public void setFranchiseeS3Co2(String franchiseeS3Co2) {
			this.franchiseeS3Co2 = franchiseeS3Co2;
		}

		public String getFranchiseeS3Co2Percentage() {
			return franchiseeS3Co2Percentage;
		}

		public void setFranchiseeS3Co2Percentage(String franchiseeS3Co2Percentage) {
			this.franchiseeS3Co2Percentage = franchiseeS3Co2Percentage;
		}

		public Boolean getCustomEFSc() {
			return customEFSc;
		}

		public void setCustomEFSc(Boolean customEFSc) {
			this.customEFSc = customEFSc;
		}

		public String getFuelSc() {
			return fuelSc;
		}

		public void setFuelSc(String fuelSc) {
			this.fuelSc = fuelSc;
		}

		public String getAmtFuelSc() {
			return amtFuelSc;
		}

		public void setAmtFuelSc(String amtFuelSc) {
			this.amtFuelSc = amtFuelSc;
		}

		public String getUnitsSc() {
			return unitsSc;
		}

		public void setUnitsSc(String unitsSc) {
			this.unitsSc = unitsSc;
		}

		public String getCalcApprSc() {
			return calcApprSc;
		}

		public void setCalcApprSc(String calcApprSc) {
			this.calcApprSc = calcApprSc;
		}

		public String getActTypeMc() {
			return actTypeMc;
		}

		public void setActTypeMc(String actTypeMc) {
			this.actTypeMc = actTypeMc;
		}

		public String getFuelSourceMc() {
			return fuelSourceMc;
		}

		public void setFuelSourceMc(String fuelSourceMc) {
			this.fuelSourceMc = fuelSourceMc;
		}

		public String getVehicleTypeMc() {
			return vehicleTypeMc;
		}

		public void setVehicleTypeMc(String vehicleTypeMc) {
			this.vehicleTypeMc = vehicleTypeMc;
		}

		public String getActAmtMc() {
			return actAmtMc;
		}

		public void setActAmtMc(String actAmtMc) {
			this.actAmtMc = actAmtMc;
		}

		public String getUnitMc() {
			return unitMc;
		}

		public void setUnitMc(String unitMc) {
			this.unitMc = unitMc;
		}

		public String getRefUsedR() {
			return refUsedR;
		}

		public void setRefUsedR(String refUsedR) {
			this.refUsedR = refUsedR;
		}

		public String getTypeACandRefEquipR() {
			return typeACandRefEquipR;
		}

		public void setTypeACandRefEquipR(String typeACandRefEquipR) {
			this.typeACandRefEquipR = typeACandRefEquipR;
		}

		public String getRefInvtryBgnYearR() {
			return refInvtryBgnYearR;
		}

		public void setRefInvtryBgnYearR(String refInvtryBgnYearR) {
			this.refInvtryBgnYearR = refInvtryBgnYearR;
		}

		public String getRefInvtryEndYearR() {
			return refInvtryEndYearR;
		}

		public void setRefInvtryEndYearR(String refInvtryEndYearR) {
			this.refInvtryEndYearR = refInvtryEndYearR;
		}

		public String getRefPurchasedR() {
			return refPurchasedR;
		}

		public void setRefPurchasedR(String refPurchasedR) {
			this.refPurchasedR = refPurchasedR;
		}

		public String getRefReturnedByUsersR() {
			return refReturnedByUsersR;
		}

		public void setRefReturnedByUsersR(String refReturnedByUsersR) {
			this.refReturnedByUsersR = refReturnedByUsersR;
		}

		public String getRefReturnedRecyclingR() {
			return refReturnedRecyclingR;
		}

		public void setRefReturnedRecyclingR(String refReturnedRecyclingR) {
			this.refReturnedRecyclingR = refReturnedRecyclingR;
		}

		public String getRefChargedEquipmentR() {
			return refChargedEquipmentR;
		}

		public void setRefChargedEquipmentR(String refChargedEquipmentR) {
			this.refChargedEquipmentR = refChargedEquipmentR;
		}

		public String getRefDeliveredR() {
			return refDeliveredR;
		}

		public void setRefDeliveredR(String refDeliveredR) {
			this.refDeliveredR = refDeliveredR;
		}

		public String getRefReturnedProducersR() {
			return refReturnedProducersR;
		}

		public void setRefReturnedProducersR(String refReturnedProducersR) {
			this.refReturnedProducersR = refReturnedProducersR;
		}

		public String getRefSentRecyclingR() {
			return refSentRecyclingR;
		}

		public void setRefSentRecyclingR(String refSentRecyclingR) {
			this.refSentRecyclingR = refSentRecyclingR;
		}

		public String getRefSentDestructionR() {
			return refSentDestructionR;
		}

		public void setRefSentDestructionR(String refSentDestructionR) {
			this.refSentDestructionR = refSentDestructionR;
		}

		public String getNameplateCapR() {
			return nameplateCapR;
		}

		public void setNameplateCapR(String nameplateCapR) {
			this.nameplateCapR = nameplateCapR;
		}

		public String getParticalChargeR() {
			return particalChargeR;
		}

		public void setParticalChargeR(String particalChargeR) {
			this.particalChargeR = particalChargeR;
		}

		public String getFullChargeR() {
			return fullChargeR;
		}

		public void setFullChargeR(String fullChargeR) {
			this.fullChargeR = fullChargeR;
		}

		public String getCalcApprPe() {
			return calcApprPe;
		}

		public void setCalcApprPe(String calcApprPe) {
			this.calcApprPe = calcApprPe;
		}

		public String getTypeEFPe() {
			return typeEFPe;
		}

		public void setTypeEFPe(String typeEFPe) {
			this.typeEFPe = typeEFPe;
		}

		public String getCustomEFPe() {
			return customEFPe;
		}

		public void setCustomEFPe(String customEFPe) {
			this.customEFPe = customEFPe;
		}

		public String getAmtElecConsumptionPe() {
			return amtElecConsumptionPe;
		}

		public void setAmtElecConsumptionPe(String amtElecConsumptionPe) {
			this.amtElecConsumptionPe = amtElecConsumptionPe;
		}

		public String getUnitsPe() {
			return unitsPe;
		}

		public void setUnitsPe(String unitsPe) {
			this.unitsPe = unitsPe;
		}

		public String getCo2() {
			return co2;
		}

		public void setCo2(String co2) {
			this.co2 = co2;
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

		public String getCo2e() {
			return co2e;
		}

		public void setCo2e(String co2e) {
			this.co2e = co2e;
		}

		public String getBiofuelCo2() {
			return biofuelCo2;
		}

		public void setBiofuelCo2(String biofuelCo2) {
			this.biofuelCo2 = biofuelCo2;
		}

		public String getEfCo2e() {
			return efCo2e;
		}

		public void setEfCo2e(String efCo2e) {
			this.efCo2e = efCo2e;
		}

		@Override
		public String toString() {
			return description + " $$ " + category + " $$ " + efDataset + " $$ " + modeTransport + " $$ " + activityType
					+ " $$ " + vehicleType + " $$ " + amtRyc + " $$ " + amtLfl + " $$ " + amtComb + " $$ " + amtComp
					+ " $$ " + amtADd + " $$ " + amtADw + " $$ " + amtActType + " $$ " + unit + " $$ " + options1
					+ " $$ " + options2 + " $$ " + options3 + " $$ " + options1F + " $$ " + options2F + " $$ "
					+ leasedSpace + " $$ " + leasedSpaceCo2 + " $$ " + leasedSpaceNh4 + " $$ " + leasedSpaceN2o + " $$ "
					+ lessorS1Co2 + " $$ " + lessorS2Co2 + " $$ " + franchisorSpace + " $$ " + franchiseeSpace + " $$ "
					+ franchiseeCo2 + " $$ " + franchiseeNh4 + " $$ " + franchiseeN2o + " $$ " + franchiseeS1Co2
					+ " $$ " + franchiseeS1Co2Percentage + " $$ " + franchiseeS2Co2 + " $$ " + franchiseeS2Co2Percentage
					+ " $$ " + franchiseeS3Co2 + " $$ " + franchiseeS3Co2Percentage + " $$ " + customEFSc + " $$ "
					+ fuelSc + " $$ " + amtFuelSc + " $$ " + unitsSc + " $$ " + calcApprSc + " $$ " + actTypeMc + " $$ "
					+ fuelSourceMc + " $$ " + vehicleTypeMc + " $$ " + actAmtMc + " $$ " + unitMc + " $$ " + refUsedR
					+ " $$ " + typeACandRefEquipR + " $$ " + refInvtryBgnYearR + " $$ " + refInvtryEndYearR + " $$ "
					+ refPurchasedR + " $$ " + refReturnedByUsersR + " $$ " + refReturnedRecyclingR + " $$ "
					+ refChargedEquipmentR + " $$ " + refDeliveredR + " $$ " + refReturnedProducersR + " $$ "
					+ refSentRecyclingR + " $$ " + refSentDestructionR + " $$ " + nameplateCapR + " $$ "
					+ particalChargeR + " $$ " + fullChargeR + " $$ " + calcApprPe + " $$ " + typeEFPe + " $$ "
					+ customEFPe + " $$ " + amtElecConsumptionPe + " $$ " + unitsPe + " $$ " + co2 + " $$ " + ch4
					+ " $$ " + n2o + " $$ " + co2e + " $$ " + biofuelCo2 + " $$ " + efCo2e;
		}

	}
}