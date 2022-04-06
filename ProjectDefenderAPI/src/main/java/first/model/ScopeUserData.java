package first.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

@Document(collection = "ScopeUserData")
public class ScopeUserData {
	@JsonSerialize(using = ToStringSerializer.class)
	@Id
	private String id;
	@Field("userId")
	private String userId;
	@Field("companyId")
	private String companyId;
	@Field("parentCompanyName")
	private String parentCompanyName;
	@Field("timestamp")
	private String timestamp;
	@Field("nameOfCreator")
	private String nameOfCreator;
	@Field("year")
	private String year;
	@Field("dataset")
	private String dataset;
	@Field("facilityName")
	private String facilityName;
	@Field("stationaryCombustion")
	private StationaryCombustionUD stationaryCombustion;
	@Field("mobileCombustion")
	private MobileCombustionUD mobileCombustion;
	@Field("refrigerants")
	private RefrigerantsUD refrigerants;
	@Field("purchasedElectricity")
	private PurchasedElectricityUD purchasedElectricity;
	@Field("transportation")
	private List<TransportUD> transportation;
	@Field("status")
	private String status;
	@Field("message")
	private String message = "";

	public ScopeUserData() {

	}

	public ScopeUserData(String userId, String companyId, String parentCompanyName, String timestamp,
			String nameOfCreator, String year, String dataset, String facilityName,
			StationaryCombustionUD stationaryCombustion, MobileCombustionUD mobileCombustion,
			RefrigerantsUD refrigerants, PurchasedElectricityUD purchasedElectricity, List<TransportUD> transportation,
			String status, String message) {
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

	public StationaryCombustionUD getStationaryCombustion() {
		return stationaryCombustion;
	}

	public void setStationaryCombustion(StationaryCombustionUD stationaryCombustion) {
		this.stationaryCombustion = stationaryCombustion;
	}

	public MobileCombustionUD getMobileCombustion() {
		return mobileCombustion;
	}

	public void setMobileCombustion(MobileCombustionUD mobileCombustion) {
		this.mobileCombustion = mobileCombustion;
	}

	public RefrigerantsUD getRefrigerants() {
		return refrigerants;
	}

	public void setRefrigerants(RefrigerantsUD refrigerants) {
		this.refrigerants = refrigerants;
	}

	public PurchasedElectricityUD getPurchasedElectricity() {
		return purchasedElectricity;
	}

	public void setPurchasedElectricity(PurchasedElectricityUD purchasedElectricity) {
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

		@Field("customEF")
		private String customEF = "";
		@Field("fuel")
		private String fuel = "";
		@Field("amtFuel")
		private String amtFuel = "0";
		@Field("units")
		private String units = "";
		@Field("co2")
		private String co2 = "0";
		@Field("ch4")
		private String ch4 = "0";
		@Field("n2o")
		private String n2o = "0";
		@Field("co2e")
		private String co2e = "0";
		@Field("biofuelCo2")
		private String biofuelCo2 = "0";
		@Field("efCo2e")
		private String efCo2e = "0";

		public StationaryCombustionUD() {

		}

		public StationaryCombustionUD(String customEF, String fuel, String amtFuel, String units, String co2,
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

		public String getCustomEF() {
			return customEF;
		}

		public void setCustomEF(String customEF) {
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
		@Field("actType")
		private String actType = "";
		@Field("fuelSource")
		private String fuelSource = "";
		@Field("vehicleType")
		private String vehicleType = "";
		@Field("actAmt")
		private String actAmt = "0";
		@Field("unit")
		private String unit = "";
		@Field("co2")
		private String co2 = "0";
		@Field("ch4")
		private String ch4 = "0";
		@Field("n2o")
		private String n2o = "0";
		@Field("co2e")
		private String co2e = "0";
		@Field("biofuelCo2")
		private String biofuelCo2 = "0";
		@Field("efCo2e")
		private String efCo2e = "0";
		@Field("description")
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
		@Field("typeACandRefEquip")
		private String typeACandRefEquip = "0";
		@Field("refUsed")
		private String refUsed = "";
		@Field("refInvtryBgnYear")
		private String refInvtryBgnYear = "0";
		@Field("refInvtryEndYear")
		private String refInvtryEndYear = "0";
		@Field("refPurchased")
		private String refPurchased = "0";
		@Field("refReturnedByUsers")
		private String refReturnedByUsers = "0";
		@Field("refReturnedRecycling")
		private String refReturnedRecycling = "0";
		@Field("refChargedEquipment")
		private String refChargedEquipment = "0";
		@Field("refDelivered")
		private String refDelivered = "0";
		@Field("refReturnedProducers")
		private String refReturnedProducers = "0";
		@Field("refSentRecycling")
		private String refSentRecycling = "0";
		@Field("refSentDestruction")
		private String refSentDestruction = "0";
		@Field("co2Equivalent")
		private String co2Equivalent = "0";
		@Field("nameplateCap")
		private String nameplateCap = "0";
		@Field("particalCharge")
		private String particalCharge = "0";
		@Field("fullCharge")
		private String fullCharge = "0";
		@Field("refChargedEquipmentZ")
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

		@Field("amtElecConsumption")
		private String amtElecConsumption = "0";
		@Field("units")
		private String units = "";
		@Field("calcAppr")
		private String calcAppr = "";
		@Field("typeEF")
		private String typeEF = "";
		@Field("customEF")
		private String customEF = "";
		@Field("co2")
		private String co2 = "0";
		@Field("ch4")
		private String ch4 = "0";
		@Field("n2o")
		private String n2o = "0";
		@Field("co2e")
		private String co2e = "0";
		@Field("efCo2e")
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

		@Field("description")
		private String description = "";
		@Field("category")
		private String category = "";
		@Field("efDataset")
		private String efDataset = "";
		@Field("modeTransport")
		private String modeTransport = "";
		@Field("activityType")
		private String activityType = "";
		@Field("vehicleType")
		private String vehicleType = "";
		@Field("amtRyc")
		private String amtRyc = "0";
		@Field("amtLfl")
		private String amtLfl = "0";
		@Field("amtComb")
		private String amtComb = "0";
		@Field("amtComp")
		private String amtComp = "0";
		@Field("amtADd")
		private String amtADd = "0";
		@Field("amtADw")
		private String amtADw = "0";
		@Field("amtActType")
		private String amtActType = "0";
		@Field("unit")
		private String unit = "";
		@Field("co2")
		private String co2 = "0";
		@Field("ch4")
		private String ch4 = "0";
		@Field("n2o")
		private String n2o = "0";
		@Field("co2e")
		private String co2e = "0";
		@Field("biofuelCo2")
		private String biofuelCo2 = "0";
		@Field("efCo2e")
		private String efCo2e = "0";

		public TransportUD() {

		}

		public TransportUD(String description, String category, String efDataset, String modeTransport,
				String activityType, String vehicleType, String amtRyc, String amtLfl, String amtComb, String amtComp,
				String amtADd, String amtADw, String amtActType, String unit, String co2, String ch4, String n2o,
				String co2e, String biofuelCo2, String efCo2e) {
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
					+ " $$ " + amtADd + " $$ " + amtADw + " $$ " + amtActType + " $$ " + unit + " $$ " + co2 + " $$ "
					+ ch4 + " $$ " + n2o + " $$ " + co2e + " $$ " + biofuelCo2 + " $$ " + efCo2e;
		}

	}
}