import java.util.List;

public class stationaryCombustion {
	int facilityid, amountOfFuel, year;
	String customEmissionFactors, fuel, units, combined;
	DataModule ob = CSVModule.init();

	public stationaryCombustion(int facilityid, int year, String customEmissionFactors, String fuel, int amountOfFuel,
			String units) {
		this.facilityid = facilityid;
		this.year = year;
		this.customEmissionFactors = customEmissionFactors;
		this.fuel = fuel;
		this.amountOfFuel = amountOfFuel;
		this.units = units;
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
			searchResult = "0";
		}
		return searchResult;
	}

	public double factorCalculate(int factorColumn) {
		float factorvalue = 0;
		float conversionValue = 0;
		double calculatedValue = 0.0;
		String conversionUnit = "";
		if (customEmissionFactors.equals("No")) {
			factorvalue = Float.parseFloat(search("Stationary Combustion", fuel, factorColumn));
			conversionUnit = search("Stationary Combustion", fuel, 8) + "_to_" + units;
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			calculatedValue = factorvalue / conversionValue * amountOfFuel / 1000;
			if (factorColumn == 3 || factorColumn == 4) {
				calculatedValue = calculatedValue / 1000;
			}
		} else if (customEmissionFactors.equals("Yes")) {
			factorvalue = Float.parseFloat(search("Custom_EF", fuel, factorColumn + 2));
			conversionUnit = search("Custom_EF", fuel, 9) + "_to_kg";
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			String conversionUnit2 = search("Custom_EF", fuel, 10) + "_to_" + units;
			float conversionValue2 = Float.parseFloat(search("Conversions", conversionUnit2, 3));
			calculatedValue = ((factorvalue * conversionValue) / conversionValue2) * amountOfFuel / 1000.0;
		}
		return calculatedValue;
	}

	public double co2Factor() {
		return factorCalculate(2);
	}

	public double ch4Factor() {
		return factorCalculate(3);
	}

	public double n2oFactor() {
		return factorCalculate(4);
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
		return factorCalculate(5);
	}

	public double efFactor(String dataset) {
		double ef = 0;
		if (customEmissionFactors.equals("No")) {
			if (dataset.equals("2014 IPCC Fifth Assessment")) {
				ef = Double.parseDouble(search("Stationary Combustion", fuel, 7));
			} else {
				ef = Double.parseDouble(search("Stationary Combustion", fuel, 6));
			}
		} else {
			ef = Double.parseDouble(search("Custom_EF", fuel, 8));
		}
		return ef;
	}
}
