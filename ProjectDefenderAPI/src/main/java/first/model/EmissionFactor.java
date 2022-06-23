package first.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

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
	private List<RefrigerantsEF> refrigerants;

	@Field("transport")
	private List<TransportEF> transport;

	@Field("mobileCombustion")
	private List<MobileCombustionEF> mobileCombustion;

	@Field("purchasedElectricity")
	private List<PurchasedElectricityEF> purchasedElectricity;

	@Field("stationaryCombustion")
	private List<StationaryCombustionEF> stationaryCombustion;

	@Field("materials")
	private List<Materials> materials;

	@Field("industry")
	private List<TransportEF> industry;

	@Field("commodity")
	private List<TransportEF> commodity;

	@Field("samples")
	private List<TransportEF> samples;

	public EmissionFactor() {

	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getVersion() {
		return version;
	}

	public List<RefrigerantsEF> getRefrigerants() {
		return refrigerants;
	}

	public List<TransportEF> getTransport() {
		return transport;
	}

	public List<MobileCombustionEF> getMobileCombustion() {
		return mobileCombustion;
	}

	public List<PurchasedElectricityEF> getPurchasedElectricity() {
		return purchasedElectricity;
	}

	public List<StationaryCombustionEF> getStationaryCombustion() {
		return stationaryCombustion;
	}

	public List<Materials> getMaterials() {
		return materials;
	}

	public List<TransportEF> getIndustry() {
		return industry;
	}

	public List<TransportEF> getCommodity() {
		return commodity;
	}

	public List<TransportEF> getSamples() {
		return samples;
	}

	public class TransportEF {

		@Field("name")
		private String name;
		@Field("co2Factor")
		private double co2Factor;
		@Field("ch4Factor")
		private double ch4Factor;
		@Field("n2oFactor")
		private double n2oFactor;
		@Field("biofuel")
		private String biofuel = "0";
		@Field("ar4")
		private double ar4;
		@Field("ar5")
		private double ar5;
		@Field("units")
		private String units;
		@Field("source")
		private String source;

		public TransportEF() {

		}

		public String getName() {
			return name;
		}

		public double getCo2Factor() {
			return co2Factor;
		}

		public double getCh4Factor() {
			return ch4Factor;
		}

		public double getN2oFactor() {
			return n2oFactor;
		}

		public String getBiofuel() {
			return biofuel;
		}

		public double getAr4() {
			return ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public String getUnits() {
			return units;
		}

		public String getSource() {
			return source;
		}

		@Override
		public String toString() {
			return name + " $$ " + co2Factor + " $$ " + ch4Factor + " $$ " + n2oFactor + " $$ " + biofuel + " $$ " + ar4
					+ " $$ " + ar5 + " $$ " + units + " $$ " + source;
		}

	}

	public class MobileCombustionEF {
		@Field("mobileFuel")
		private String mobileFuel;
		@Field("co2Factor")
		private double co2Factor = 0;
		@Field("ch4Factor")
		private double ch4Factor;
		@Field("n2oFactor")
		private double n2oFactor;
		@Field("biogenicCO2Factor")
		private String biogenicCO2Factor = "0";
		@Field("ar4")
		private double ar4;
		@Field("ar5")
		private double ar5;
		@Field("stdUnit")
		private String stdUnit;
		@Field("source")
		private String source;
		@Field("defAvgFuelEff")
		private double defAvgFuelEff;
		@Field("mpgUnits")
		private String mpgUnits;
		@Field("co4Factor")
		private double co4Factor;
		@Field("no2Factor")
		private double no2Factor;

		MobileCombustionEF() {
		}

		public String getMobileFuel() {
			return mobileFuel;
		}

		public double getCo2Factor() {
			return co2Factor;
		}

		public double getCh4Factor() {
			return ch4Factor;
		}

		public double getN2oFactor() {
			return n2oFactor;
		}

		public String getBiogenicCO2Factor() {
			return biogenicCO2Factor = "";
		}

		public double getAr4() {
			return ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public String getStdUnit() {
			return stdUnit;
		}

		public String getSource() {
			return source;
		}

		public double getDefAvgFuelEff() {
			return defAvgFuelEff;
		}

		public String getMpgUnits() {
			return mpgUnits;
		}

		public double getCo4Factor() {
			return co4Factor;
		}

		public double getNo2Factor() {
			return no2Factor;
		}

		@Override
		public String toString() {
			return mobileFuel + " $$ " + co2Factor + " $$ " + ch4Factor + " $$ " + n2oFactor + " $$ "
					+ biogenicCO2Factor + " $$ " + ar4 + " $$ " + ar5 + " $$ " + stdUnit + " $$ " + source + " $$ "
					+ defAvgFuelEff + " $$ " + mpgUnits + " $$ " + co4Factor + " $$ " + no2Factor;
		}
	}

	public class PurchasedElectricityEF {
		@Field("name")
		private String name;
		@Field("co2Factor")
		private double co2Factor;
		@Field("ch4Factor")
		private double ch4Factor;
		@Field("n2oFactor")
		private double n2oFactor;
		@Field("ar4")
		private double ar4;
		@Field("ar5")
		private double ar5;
		@Field("units")
		private String units;
		@Field("source")
		private String source;
		@Field("type")
		private String type;

		PurchasedElectricityEF() {
		}

		public String getName() {
			return name;
		}

		public double getCo2Factor() {
			return co2Factor;
		}

		public double getCh4Factor() {
			return ch4Factor;
		}

		public double getN2oFactor() {
			return n2oFactor;
		}

		public double getAr4() {
			return ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public String getUnits() {
			return units;
		}

		public String getSource() {
			return source;
		}

		public String getType() {
			return type;
		}

		@Override
		public String toString() {
			return name + " $$ " + co2Factor + " $$ " + ch4Factor + " $$ " + n2oFactor + " $$ " + ar4 + " $$ " + ar5
					+ " $$ " + units + " $$ " + source + " $$ " + type;
		}

	}

	public class StationaryCombustionEF {
		@Field("fuelType")
		private String fuelType;
		@Field("Heat Content (HHV)")
		private double heatContent;
		@Field("co2Factor")
		private double co2Factor = 0;
		@Field("ch4Factor")
		private double ch4Factor;
		@Field("n2oFactor")
		private double n2oFactor;
		@Field("biogenicCo2Factor")
		private double biogenicCo2Factor = 0;
		@Field("ar4")
		private double ar4;
		@Field("ar5")
		private double ar5;
		@Field("units")
		private String units;
		@Field("source")
		private String source;
		@Field("fuelCategory")
		private String fuelCategory;

		StationaryCombustionEF() {
		}

		public String getFuelType() {
			return fuelType;
		}

		public double getHeatContent() {
			return heatContent;
		}

		public double getCo2Factor() {
			return co2Factor;
		}

		public double getCh4Factor() {
			return ch4Factor;
		}

		public double getN2oFactor() {
			return n2oFactor;
		}

		public double getBiogenicCo2Factor() {
			return biogenicCo2Factor;
		}

		public double getAr4() {
			return ar4;
		}

		public double getAr5() {
			return ar5;
		}

		public String getUnits() {
			return units;
		}

		public String getSource() {
			return source;
		}

		public String getFuelCategory() {
			return fuelCategory;
		}

		@Override
		public String toString() {
			return fuelType + " $$ " + heatContent + " $$ " + co2Factor + " $$ " + ch4Factor + " $$ " + n2oFactor
					+ " $$ " + biogenicCo2Factor + " $$ " + ar4 + " $$ " + ar5 + " $$ " + units + " $$ " + source
					+ " $$ " + fuelCategory;
		}

	}

	public class RefrigerantsEF {

		@Field("commonName")
		private String commonName;
		@Field("formula")
		private String formula;
		@Field("chemicalName")
		private String chemicalName = "";
		@Field("ar4")
		private String ar4;
		@Field("source1")
		private String source1;
		@Field("ar5")
		private String ar5;
		@Field("source2")
		private String source2;

		public RefrigerantsEF() {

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

		@Override
		public String toString() {
			return commonName + " $$ " + formula + " $$ " + chemicalName + " $$ " + ar4 + " $$ " + source1 + " $$ "
					+ ar5 + " $$ " + source2;
		}

	}

	public class Materials {
		@Field("name")
		private String name;
		@Field("recycled")
		private String recycled;
		@Field("landfilled")
		private String landfilled;
		@Field("combusted")
		private String combusted;
		@Field("composted")
		private String composted;
		@Field("dry_digestate")
		private String dry_digestate;
		@Field("wet_digestate")
		private String wet_digestate;

		public Materials() {

		}

		public String getName() {
			return name;
		}

		public String getRecycled() {
			return recycled;
		}

		public String getLandfilled() {
			return landfilled;
		}

		public String getCombusted() {
			return combusted;
		}

		public String getComposted() {
			return composted;
		}

		public String getDry_digestate() {
			return dry_digestate;
		}

		public String getWet_digestate() {
			return wet_digestate;
		}

		@Override
		public String toString() {
			return name + " $$ " + recycled + " $$ " + landfilled + " $$ " + combusted + " $$ " + composted + " $$ "
					+ dry_digestate + " $$ " + wet_digestate;
		}
	}
}
