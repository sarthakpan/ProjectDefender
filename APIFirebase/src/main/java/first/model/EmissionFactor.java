package first.model;

import java.util.List;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "emissionFactors")
public class EmissionFactor {

	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;

	@PropertyName("name")
	private String name;

	@PropertyName("version")
	private String version;

	@PropertyName("refrigerants")
	private List<RefrigerantsEF> refrigerants;

	@PropertyName("transport")
	private List<TransportEF> transport;

	@PropertyName("mobileCombustion")
	private List<MobileCombustionEF> mobileCombustion;

	@PropertyName("purchasedElectricity")
	private List<PurchasedElectricityEF> purchasedElectricity;

	@PropertyName("stationaryCombustion")
	private List<StationaryCombustionEF> stationaryCombustion;

	@PropertyName("materials")
	private List<Materials> materials;

	@PropertyName("industry")
	private List<TransportEF> industry;

	@PropertyName("commodity")
	private List<TransportEF> commodity;

	@PropertyName("samples")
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

	public static class TransportEF {

		@PropertyName("name")
		private String name;
		@PropertyName("co2Factor")
		private double co2Factor;
		@PropertyName("ch4Factor")
		private double ch4Factor;
		@PropertyName("n2oFactor")
		private double n2oFactor;
		@PropertyName("biofuel")
		private String biofuel = "0";
		@PropertyName("ar4")
		private double ar4;
		@PropertyName("ar5")
		private double ar5;
		@PropertyName("units")
		private String units;
		@PropertyName("source")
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

	public static class MobileCombustionEF {
		@PropertyName("mobileFuel")
		private String mobileFuel;
		@PropertyName("co2Factor")
		private double co2Factor = 0;
		@PropertyName("ch4Factor")
		private double ch4Factor;
		@PropertyName("n2oFactor")
		private double n2oFactor;
		@PropertyName("biogenicCO2Factor")
		private double biogenicCO2Factor = 0;
		@PropertyName("ar4")
		private double ar4;
		@PropertyName("ar5")
		private double ar5;
		@PropertyName("stdUnit")
		private String stdUnit;
		@PropertyName("source")
		private String source;
		@PropertyName("defAvgFuelEff")
		private double defAvgFuelEff;
		@PropertyName("mpgUnits")
		private String mpgUnits;
		@PropertyName("co4Factor")
		private double co4Factor;
		@PropertyName("no2Factor")
		private double no2Factor;

		public MobileCombustionEF() {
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

		public double getBiogenicCO2Factor() {
			return biogenicCO2Factor = 0;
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

	public static class PurchasedElectricityEF {
		@PropertyName("name")
		private String name;
		@PropertyName("co2Factor")
		private double co2Factor;
		@PropertyName("ch4Factor")
		private double ch4Factor;
		@PropertyName("n2oFactor")
		private double n2oFactor;
		@PropertyName("ar4")
		private double ar4;
		@PropertyName("ar5")
		private double ar5;
		@PropertyName("units")
		private String units;
		@PropertyName("source")
		private String source;
		@PropertyName("type")
		private String type;

		public PurchasedElectricityEF() {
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

	public static class StationaryCombustionEF {
		@PropertyName("fuelType")
		private String fuelType;
		@PropertyName("Heat Content (HHV)")
		private double heatContent;
		@PropertyName("co2Factor")
		private double co2Factor = 0;
		@PropertyName("ch4Factor")
		private double ch4Factor;
		@PropertyName("n2oFactor")
		private double n2oFactor;
		@PropertyName("biogenicCo2Factor")
		private double biogenicCo2Factor = 0;
		@PropertyName("ar4")
		private double ar4;
		@PropertyName("ar5")
		private double ar5;
		@PropertyName("units")
		private String units;
		@PropertyName("source")
		private String source;
		@PropertyName("fuelCategory")
		private String fuelCategory;

		public StationaryCombustionEF() {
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

	public static class RefrigerantsEF {

		@PropertyName("commonName")
		private String commonName;
		@PropertyName("formula")
		private String formula;
		@PropertyName("chemicalName")
		private String chemicalName = "";
		@PropertyName("ar4")
		private String ar4;
		@PropertyName("source1")
		private String source1;
		@PropertyName("ar5")
		private String ar5;
		@PropertyName("source2")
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

	public static class Materials {
		@PropertyName("name")
		private String name;
		@PropertyName("recycled")
		private String recycled;
		@PropertyName("landfilled")
		private double landfilled;
		@PropertyName("combusted")
		private double combusted;
		@PropertyName("composted")
		private double composted;
		@PropertyName("dry_digestate")
		private double dry_digestate;
		@PropertyName("wet_digestate")
		private double wet_digestate;

		public Materials() {

		}

		public String getName() {
			return name;
		}

		public String getRecycled() {
			return recycled;
		}

		public double getLandfilled() {
			return landfilled;
		}

		public double getCombusted() {
			return combusted;
		}

		public double getComposted() {
			return composted;
		}

		public double getDry_digestate() {
			return dry_digestate;
		}

		public double getWet_digestate() {
			return wet_digestate;
		}

		@Override
		public String toString() {
			return name + " $$ " + recycled + " $$ " + landfilled + " $$ " + combusted + " $$ " + composted + " $$ "
					+ dry_digestate + " $$ " + wet_digestate;
		}
	}
}
