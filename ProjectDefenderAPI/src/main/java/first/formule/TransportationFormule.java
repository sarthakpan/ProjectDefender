package first.formule;

import java.util.List;

import first.controller.BaseController;

public class TransportationFormule {
	int amountOfActivityType;
	String emissionFactorDataset, activityType, vehicleType, units, companyId;
	BaseController ob = new BaseController();

	public TransportationFormule(int amountOfActivityType, String emissionFactorDataset, String activityType,
			String vehicleType, String units, String companyId) {
		this.amountOfActivityType = amountOfActivityType;
		this.emissionFactorDataset = emissionFactorDataset;
		this.activityType = activityType;
		this.vehicleType = vehicleType;
		this.units = units;
		this.companyId = companyId;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";

		List<List<String>> tableData = ob.getTableData(searchTableName, companyId);
		for (int i = 0; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(searchValue)) {
				searchResult = tableData.get(i).get(searchColumn);
			}
		}
		if (searchResult.equals("")) {
			System.out.println("Search Failed for table: " + searchTableName + " with value: " + searchValue
					+ " in column: " + searchColumn);
			searchResult = "0.0";
		}
		return searchResult;
	}

	public double factorCalculate(int factorColumn) {
		float factorvalue = 0;
		float conversionValue = 0;
		double calculatedValue = 0.0;
		String conversionUnit = "";
		String searchTable = "Transport";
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
				if (emissionFactorDataset.equals("Industry"))
					searchTable = "Industry";
				else if (emissionFactorDataset.equals("Commodity"))
					searchTable = "Commodity";
				factorvalue = Float.parseFloat(search(searchTable, vehicleType, factorColumn));
				conversionUnit = search(searchTable, vehicleType, 7) + "_to_" + units;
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

	public double Co2eFactorMat(int amtRyc, int amtLfl, int amtComb, int amtComp, int amtADd, int amtADw) {
		double co2e = 0.0;
		double conversionValue = 0.907185;
		List<String> searchResult = null;

		List<List<String>> tableData = ob.getTableData("Materials", companyId);
		for (int i = 0; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(vehicleType)) {
				searchResult = tableData.get(i);
			}
		}
//		System.out.println(searchResult);
		co2e = (amtRyc * Double.parseDouble(searchResult.get(1)) + amtLfl * Double.parseDouble(searchResult.get(2))
				+ amtComb * Double.parseDouble(searchResult.get(3)) + amtComp * Double.parseDouble(searchResult.get(4))
				+ amtADd * Double.parseDouble(searchResult.get(5)) + amtADw * Double.parseDouble(searchResult.get(6)))
				* conversionValue;

		return co2e;
	}

}
