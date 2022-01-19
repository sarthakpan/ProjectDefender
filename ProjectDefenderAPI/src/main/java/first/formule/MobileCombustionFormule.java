package first.formule;

import java.util.List;

import first.controller.BaseController;

public class MobileCombustionFormule {
	int activityAmount;
	String activityType, vehicleType, fuelSource, unitOfFuel, companyId;
	BaseController ob = new BaseController();

	public MobileCombustionFormule(String activityType, String fuelSource, String vehicleType, int activityAmount,
			String unitOfFuel, String companyId) {
		this.activityType = activityType;
		this.vehicleType = vehicleType;
		this.fuelSource = fuelSource;
		this.unitOfFuel = unitOfFuel;
		this.activityAmount = activityAmount;
		this.companyId = companyId;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";

		List<List<String>> tableData = ob.getTableData(searchTableName, companyId);
		for (int i = 0; i < tableData.size(); i++) {

			if ((tableData.get(i).get(0).strip()).equals(searchValue)) {
				searchResult = tableData.get(i).get(searchColumn);
				break;
			}
		}
		if (searchResult.equals("")) {
			System.out.println("\n\nSearch Failed for table: " + searchTableName + " with value: " + searchValue
					+ " in column number: " + searchColumn);
		}
		return searchResult;
	}

	public double factorCalculate(int factorColumn) {
		float factorvalue = 0;
		float conversionValue = 0;
		double calculatedValue = 0.0;
		String conversionUnit = "";
		String searchMobileFuel = fuelSource + " - " + vehicleType;
		if (activityType.equals("Fuel Use")) {
			String mpgUnits = search("Mobile Combustion", searchMobileFuel, 7);
			conversionUnit = mpgUnits + "_to_" + unitOfFuel;
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			factorvalue = Float.parseFloat(search("Mobile Combustion", searchMobileFuel, factorColumn));
			calculatedValue = factorvalue / conversionValue * activityAmount / 1000.0;

		} else if (activityType.equals("Distance Activity")) {
			conversionUnit = "mile_to_" + unitOfFuel;
			float defaultAverageFuelEfficiency = Float.parseFloat(search("Mobile Combustion", searchMobileFuel, 9));
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			factorvalue = Float.parseFloat(search("Mobile Combustion", searchMobileFuel, factorColumn));
			calculatedValue = factorvalue * (activityAmount / (defaultAverageFuelEfficiency * conversionValue))
					/ 1000.0;
		} else if (activityType.equals("Custom emission factor")) {
			factorvalue = Float.parseFloat(search("Custom_EF", fuelSource, factorColumn + 3));
			conversionUnit = search("Custom_EF", fuelSource, 9) + "_to_kg";
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			String conversionUnit2 = search("Custom_EF", fuelSource, 10) + "_to_" + unitOfFuel;
			float conversionValue2 = Float.parseFloat(search("Conversions", conversionUnit2, 3));
			calculatedValue = ((factorvalue * conversionValue) / conversionValue2) * activityAmount / 1000.0;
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

	public double bioCo2Factor() {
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

	public double efFactor(String dataset) {
		String combined = fuelSource + " - " + vehicleType;
		double ef = 0;
		if (activityType.equals("Fuel Use") || activityType.equals("Distance Activity")) {
			if (dataset.equals("2014 IPCC Fifth Assessment")) {
				ef = Double.parseDouble(search("Mobile Combustion", combined, 6));
			} else {
				ef = Double.parseDouble(search("Mobile Combustion", combined, 5));
			}
		} else if (activityType.equals("Custom emission factor")) {
			ef = Double.parseDouble(search("Custom_EF", fuelSource, 8));
		}
		return ef;
	}
}
