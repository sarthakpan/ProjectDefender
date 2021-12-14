import java.util.List;

public class transportation {
	int year, amountOfActivityType;
	double converted, res;
	String category, emissionFactorDataset, modeOfTransport, activityType, vehicleType, units;
	DataModule ob = CSVModule.init();

	public transportation(int year2, int aoatype2, String category2, String dataset2, String mot2, String atype2,
			String vtype2, String units2) {
		this.year = year2;
		this.amountOfActivityType = aoatype2;
		this.category = category2;
		this.emissionFactorDataset = dataset2;
		this.modeOfTransport = mot2;
		this.activityType = atype2;
		this.vehicleType = vtype2;
		this.units = units2;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";

		List<List<String>> tableData = ob.getTableData(searchTableName);
		for (int i = 1; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(searchValue)) {
				searchResult = tableData.get(i).get(searchColumn);
			}
		}
		if (searchResult.equals("")) {
			System.out.println("Search Failed for table: " + searchTableName + " with value: " + searchValue
					+ " in column: " + tableData.get(0).get(searchColumn));
			searchResult = "0.0";
		}
		return searchResult;
	}

	public double factorCalculate(int factorColumn) {
		float factorvalue = 0;
		float conversionValue = 0;
		double calculatedValue = 0.0;
		String conversionUnit = "";
		// String searchMobileFuel = fuelSource + " - " + vehicleType;
		if (emissionFactorDataset.equals("Custom emission factor")) {
			factorvalue = Float.parseFloat(search("Custom_EF", activityType, factorColumn + 3));
			conversionUnit = search("Custom_EF", activityType, 9) + "_to_kg";
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			String conversionUnit2 = search("Custom_EF", activityType, 10) + "_to_" + units;
			float conversionValue2 = Float.parseFloat(search("Conversions", conversionUnit2, 3));
			calculatedValue = ((factorvalue * conversionValue) / conversionValue2) * amountOfActivityType / 1000.0;
		} else {
			if (factorColumn == 1 && search("Transport", vehicleType, 4).equals("Yes")) {
				calculatedValue = 0;
			} else {
				factorvalue = Float.parseFloat(search("Transport", vehicleType, factorColumn));
				conversionUnit = search("Transport", vehicleType, 7) + "_to_" + units;
				conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
				calculatedValue = factorvalue / conversionValue * amountOfActivityType / 1000;
				if (factorColumn == 2 || factorColumn == 3) {
					calculatedValue = calculatedValue / 1000;
				}
			}
		}
		return calculatedValue;
	}

	public double co2Factor() {
		return factorCalculate(1);
	}

	public double ch4Factor() {
		return factorCalculate(2);
	}

	public double n2oFactor() {
		return factorCalculate(3);
	}

	public double Co2eFactor(String data, double co2, double ch4, double n2o) {
		double co2e = 0;
		if (data.equals("2014 IPCC Fifth Assessment")) {
			co2e = (co2 * 1) + (ch4 * 28) + (n2o * 265);
		} else if (data.equals("2007 IPCC Fourth Assessment")) {
			co2e = (co2 * 1) + (ch4 * 25) + (n2o * 298);
		}
		return co2e;
	}

	public double bioCo2Factor() {
		return factorCalculate(4);
	}

	public double efFactor(String dataset) {
		double ef = 0;
		if (dataset.equals("Custom emission factor")) {
			ef = Double.parseDouble(search("Custom_EF", activityType, 8));
		} else {
			if (dataset.equals("2014 IPCC Fifth Assessment")) {
				ef = Double.parseDouble(search("Transport", vehicleType, 6));
			} else {
				ef = Double.parseDouble(search("Transport", vehicleType, 5));
			}

		}
		return ef;
	}

}
