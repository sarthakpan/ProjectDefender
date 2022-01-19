package first.formule;

import java.util.List;

import first.controller.BaseController;

public class PurchasedFormule {
	int facilityId, amountOfElectricityConsumption;
	String units, CalculationApproach, TypeOfEmissionFactor, CustomEmissionFactor, companyId;
	BaseController ob = new BaseController();

	public PurchasedFormule(int facilityId, int amountOfElectricityConsumption, String units,
			String CalculationApproach, String TypeOfEmissionFactor, String CustomEmissionFactor, String companyId) {
		this.facilityId = facilityId;
		this.amountOfElectricityConsumption = amountOfElectricityConsumption;
		this.units = units;
		this.CalculationApproach = CalculationApproach;
		this.TypeOfEmissionFactor = TypeOfEmissionFactor;
		this.CustomEmissionFactor = CustomEmissionFactor;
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

	public String search(String searchTableName, String searchValue, int searchColumn, String searchCategory) {
		String searchResult = "";
		List<List<String>> tableData = ob.getTableData(searchTableName, companyId);
		for (int i = 0; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(searchValue)
					&& tableData.get(i).get(8).strip().equals(searchCategory)) {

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

	public double factorCalculate(int factorColumn) throws Exception {
		float factorvalue = 0;
		float conversionValue = 0;
		double calculatedValue = 0.0;
		String conversionUnit = "";
		if (CalculationApproach.equals("Heat/Steam") && TypeOfEmissionFactor.equals("Grid Average/Location Based")) {
			factorvalue = Float.parseFloat(search("Purchased Electricity", "Steam and Heat", factorColumn));
			conversionUnit = "mmBtu_to_" + units;
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			calculatedValue = factorvalue / conversionValue * amountOfElectricityConsumption / 1000;
		} else if (TypeOfEmissionFactor.equals("Grid Average/Location Based")) {
			String s = search("Facility", Integer.toString(facilityId), 1);
			factorvalue = Float
					.parseFloat(search("Purchased Electricity", s, factorColumn, "Grid Region - Location Based"));
			conversionUnit = search("Purchased Electricity", s, 6, "Grid Region - Location Based") + "_to_" + units;
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			calculatedValue = factorvalue / conversionValue * amountOfElectricityConsumption / 1000;
		} else if (TypeOfEmissionFactor.equals("Residual Mix")) {
			String s = search("Facility", Integer.toString(facilityId), 1);
			factorvalue = Float.parseFloat(
					search("Purchased Electricity", s, factorColumn, "eGrid Subregion - Residual Mix - Market Based"));
			conversionUnit = search("Purchased Electricity", s, 6, "eGrid Subregion - Residual Mix - Market Based")
					+ "_to_" + units;
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			calculatedValue = factorvalue / conversionValue * amountOfElectricityConsumption / 1000;
		} else if (TypeOfEmissionFactor.equals("Custom emission factor")) {
			factorvalue = Float.parseFloat(search("Custom_EF", CustomEmissionFactor, factorColumn + 3));
			conversionUnit = search("Custom_EF", CustomEmissionFactor, 9) + "_to_kg";
			conversionValue = Float.parseFloat(search("Conversions", conversionUnit, 3));
			String conversionUnit2 = search("Custom_EF", CustomEmissionFactor, 10) + "_to_" + units;
			float conversionValue2 = Float.parseFloat(search("Conversions", conversionUnit2, 3));
			calculatedValue = ((factorvalue * conversionValue) / conversionValue2) * amountOfElectricityConsumption
					/ 1000.0;
		}
		return calculatedValue;
	}

	public double co2Factor() throws Exception {
		return factorCalculate(1);
	}

	public double ch4Factor() throws Exception {
		return factorCalculate(2);
	}

	public double n2oFactor() throws Exception {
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

	public double purchased_EF(String parameter) throws NumberFormatException, Exception {
		double ef = 0;
		if (CalculationApproach.equals("Heat/Steam") && TypeOfEmissionFactor.equals("Grid Average/Location Based")) {
			if (parameter.equals("2014 IPCC Fifth Assessment")) {
				ef = Float.parseFloat(search("Purchased Electricity", "Steam and Heat", 4));
			} else {
				ef = Float.parseFloat(search("Purchased Electricity", "Steam and Heat", 5));
			}
		} else if (TypeOfEmissionFactor.equals("Grid Average/Location Based")) {
			String s = search("Facility", Integer.toString(facilityId), 1);
			if (parameter.equals("2014 IPCC Fifth Assessment")) {
				ef = Double.parseDouble(search("Purchased Electricity", s, 5, "Grid Region - Location Based"));
			} else {
				ef = Double.parseDouble(search("Purchased Electricity", s, 4, "Grid Region - Location Based"));
			}
		} else if (TypeOfEmissionFactor.equals("Residual Mix")) {
			String s = search("Facility", Integer.toString(facilityId), 1);
			if (parameter.equals("2014 IPCC Fifth Assessment")) {
				ef = Double.parseDouble(
						search("Purchased Electricity", s, 5, "eGrid Subregion - Residual Mix - Market Based"));
			} else {
				ef = Double.parseDouble(
						search("Purchased Electricity", s, 4, "eGrid Subregion - Residual Mix - Market Based"));
			}
		} else {
			ef = Double.parseDouble(search("Custom_EF", CustomEmissionFactor, 8));
		}
		return ef;
	}
}