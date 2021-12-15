package first.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

//@JsonInclude(Include.NON_NULL)
@Document(collection = "EmissionFactors")
public class EmissionFactor {

	@JsonSerialize(using = ToStringSerializer.class)

	@Id
	private String id;

	@Field("name")
	private String name;

	@Field("version")
	private String version;

	@Field("refrigerants")
	private List<Refrigerants> refrigerants;

	@Field("transport")
	private List<Transport> transport;

	@Field("mobileCombustion")
	private List<MobileCombustion> mobileCombustion;

	@Field("purchasedElectricity")
	private List<PurchasedElectricity> purchasedElectricity;

	@Field("stationaryCombustion")
	private List<StationaryCombustion> stationaryCombustion;

	public EmissionFactor() {

	}

	public String getName() {
		return name;
	}

	public String getVersion() {
		return version;
	}

	public List<Refrigerants> getRefrigerants() {
		return refrigerants;
	}

	public List<Transport> getTransport() {
		return transport;
	}

	public List<MobileCombustion> getMobileCombustion() {
		return mobileCombustion;
	}

	public List<PurchasedElectricity> getPurchasedElectricity() {
		return purchasedElectricity;
	}

	public List<StationaryCombustion> getStationaryCombustion() {
		return stationaryCombustion;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public void setRefrigerants(List<Refrigerants> refrigerants) {
		this.refrigerants = refrigerants;
	}

	public void setTransport(List<Transport> transport) {
		this.transport = transport;
	}

	public void setMobileCombustion(List<MobileCombustion> mobileCombustion) {
		this.mobileCombustion = mobileCombustion;
	}

	public void setPurchasedElectricity(List<PurchasedElectricity> purchasedElectricity) {
		this.purchasedElectricity = purchasedElectricity;
	}

	public void setStationaryCombustion(List<StationaryCombustion> stationaryCombustion) {
		this.stationaryCombustion = stationaryCombustion;
	}

	class Refrigerants {

		@Field("Common Name")
		private String commonName;
		@Field("Formula")
		private String formula;
		@Field("Chemical Name")
		private String chemicalName;
		@Field("AR4")
		private String ar4;
		@Field("Source 1")
		private String source1;
		@Field("AR5")
		private String ar5;
		@Field("Source 2")
		private String source2;

		public Refrigerants() {

		}

		public String getCommonName() {
			return commonName;
		}

		public String getFormula() {
			return formula;
		}

		public String getChemicalName() {
			return chemicalName;
		}

		public String getAr4() {
			return ar4;
		}

		public String getSource1() {
			return source1;
		}

		public String getAr5() {
			return ar5;
		}

		public String getSource2() {
			return source2;
		}
	}

	class Transport {

		@Field("Lookup name")
		private String lookupName;
		@Field("CO2 Factor (kg / unit)")
		private double co2Factor;
		@Field("CH4 Factor (g / unit)")
		private double ch4Factor;
		@Field("N2O Factor (g / unit)")
		private double n2oFactor;
		@Field("Biofuel?")
		private String biofuel;
		@Field("AR4 (kgCO2e)")
		private double ar4;
		@Field("AR5 (kgCO2e)")
		private double ar5;
		@Field("Units")
		private String units;
		@Field("Source")
		private String source;

		public Transport() {

		}

		public String getLookupName() {
			return lookupName;
		}

		public void setLookupName(String lookupName) {
			this.lookupName = lookupName;
		}

		public double getCo2Factor() {
			return co2Factor;
		}

		public void setCo2Factor(double co2Factor) {
			this.co2Factor = co2Factor;
		}

		public double getCh4Factor() {
			return ch4Factor;
		}

		public void setCh4Factor(double ch4Factor) {
			this.ch4Factor = ch4Factor;
		}

		public double getN2oFactor() {
			return n2oFactor;
		}

		public void setN2oFactor(double n2oFactor) {
			this.n2oFactor = n2oFactor;
		}

		public String getBiofuel() {
			return biofuel;
		}

		public void setBiofuel(String biofuel) {
			this.biofuel = biofuel;
		}

		public double getAr4() {
			return ar4;
		}

		public void setAr4(double ar4) {
			this.ar4 = ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public void setAr5(double ar5) {
			this.ar5 = ar5;
		}

		public String getUnits() {
			return units;
		}

		public void setUnits(String units) {
			this.units = units;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}
	}

	class MobileCombustion {
		@Field("Mobile Fuel")
		private String mobileFuel;
		@Field("CO2	Factor (kg / unit)")
		private double co2;
		@Field("CH4 Factor (kg / unit)")
		private double ch4;
		@Field("N2O Factor (kg / unit)")
		private double n2o;
		@Field("Biogenic CO2 (kg Biogenic CO2 per mmBtu)")
		private double bioCo2;
		@Field("AR4 (kgCO2e)")
		private double ar4;
		@Field("AR5 (kgCO2e)")
		private double ar5;
		@Field("Standardized unit")
		private String stdUnit;
		@Field("Source")
		private String source;
		@Field("Default Average Fuel Efficiency (mpg/mpge)")
		private double defAvgFuelEff;
		@Field("MPG Units")
		private String mpgUnits;
		@Field("kg CO4")
		private double co4;
		@Field("kg NO2")
		private double no2;

		public String getMobileFuel() {
			return mobileFuel;
		}

		public void setMobileFuel(String mobileFuel) {
			this.mobileFuel = mobileFuel;
		}

		public double getCo2() {
			return co2;
		}

		public void setCo2(double co2) {
			this.co2 = co2;
		}

		public double getCh4() {
			return ch4;
		}

		public void setCh4(double ch4) {
			this.ch4 = ch4;
		}

		public double getN2o() {
			return n2o;
		}

		public void setN2o(double n2o) {
			this.n2o = n2o;
		}

		public double getBioCo2() {
			return bioCo2;
		}

		public void setBioCo2(double bioCo2) {
			this.bioCo2 = bioCo2;
		}

		public double getAr4() {
			return ar4;
		}

		public void setAr4(double ar4) {
			this.ar4 = ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public void setAr5(double ar5) {
			this.ar5 = ar5;
		}

		public String getStdUnit() {
			return stdUnit;
		}

		public void setStdUnit(String stdUnit) {
			this.stdUnit = stdUnit;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}

		public double getDefAvgFuelEff() {
			return defAvgFuelEff;
		}

		public void setDefAvgFuelEff(double defAvgFuelEff) {
			this.defAvgFuelEff = defAvgFuelEff;
		}

		public String getMpgUnits() {
			return mpgUnits;
		}

		public void setMpgUnits(String mpgUnits) {
			this.mpgUnits = mpgUnits;
		}

		public double getCo4() {
			return co4;
		}

		public void setCo4(double co4) {
			this.co4 = co4;
		}

		public double getNo2() {
			return no2;
		}

		public void setNo2(double no2) {
			this.no2 = no2;
		}
	}

	class PurchasedElectricity {
		@Field("Name")
		private String name;
		@Field("CO2 Factor (kg/kWh)")
		private double co2;
		@Field("CH4 Factor (kg/kWh)")
		private double ch4;
		@Field("N2O Factor (kg/kWh)")
		private double no2;
		@Field("AR4 (kgCO2e)")
		private double ar4;
		@Field("AR5 (kgCO2e)")
		private double ar5;
		@Field("Units")
		private String units;
		@Field("Source")
		private String source;
		@Field("Type")
		private String type;

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public double getCo2() {
			return co2;
		}

		public void setCo2(double co2) {
			this.co2 = co2;
		}

		public double getCh4() {
			return ch4;
		}

		public void setCh4(double ch4) {
			this.ch4 = ch4;
		}

		public double getNo2() {
			return no2;
		}

		public void setNo2(double no2) {
			this.no2 = no2;
		}

		public double getAr4() {
			return ar4;
		}

		public void setAr4(double ar4) {
			this.ar4 = ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public void setAr5(double ar5) {
			this.ar5 = ar5;
		}

		public String getUnits() {
			return units;
		}

		public void setUnits(String units) {
			this.units = units;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}
	}

	class StationaryCombustion {
		@Field("Fuel Type")
		private String type;
		@Field("Heat Content (HHV)")
		private double heatContent;
		@Field("CO2 Factor (kg CO2 per mmBtu)")
		private double co2;
		@Field("CH4 Factor (g CH4 per mmBtu)")
		private double ch4;
		@Field("N2O Factor (g N2O per mmBtu)")
		private double n2o;
		@Field("Biogenic CO2 Factor (kg Biogenic CO2 per mmBtu)")
		private double bioCo2;
		@Field("AR4 (kgCO2e)")
		private double ar4;
		@Field("AR5 (kgCO2e)")
		private double ar5;
		@Field("Units")
		private String units;
		@Field("Source")
		private String source;
		@Field("Fuel Category")
		private String category;

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public double getHeatContent() {
			return heatContent;
		}

		public void setHeatContent(double heatContent) {
			this.heatContent = heatContent;
		}

		public double getCo2() {
			return co2;
		}

		public void setCo2(double co2) {
			this.co2 = co2;
		}

		public double getCh4() {
			return ch4;
		}

		public void setCh4(double ch4) {
			this.ch4 = ch4;
		}

		public double getN2o() {
			return n2o;
		}

		public void setN2o(double n2o) {
			this.n2o = n2o;
		}

		public double getBioCo2() {
			return bioCo2;
		}

		public void setBioCo2(double bioCo2) {
			this.bioCo2 = bioCo2;
		}

		public double getAr4() {
			return ar4;
		}

		public void setAr4(double ar4) {
			this.ar4 = ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public void setAr5(double ar5) {
			this.ar5 = ar5;
		}

		public String getUnits() {
			return units;
		}

		public void setUnits(String units) {
			this.units = units;
		}

		public String getSource() {
			return source;
		}

		public void setSource(String source) {
			this.source = source;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}
	}
}
