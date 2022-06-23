package first.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import first.model.Business;
import first.model.Business.CustomEmissionFactors;
import first.model.Business.FacilityInformation;
import first.model.Conversions;
import first.model.EmissionFactor;
import first.model.EmissionFactor.Materials;
import first.model.EmissionFactor.MobileCombustionEF;
import first.model.EmissionFactor.PurchasedElectricityEF;
import first.model.EmissionFactor.RefrigerantsEF;
import first.model.EmissionFactor.StationaryCombustionEF;
import first.model.EmissionFactor.TransportEF;

public class BaseController {
	static List<EmissionFactor> efData;
	static List<Business> businessData;
//	static List<Dropdown> dropdownData;
	static List<Conversions> conversionsData;
//	static List<Users> userData;
//	static List<ScopeUserData> sudData;

	public Business getBusinessByCompany(String companyId) {
		for (Business each : businessData) {
			if (each.getCompanyId().equals(companyId))
				return each;
		}
		return new Business();
	}

	public List<List<String>> getTableData(String tableName, String companyId) {
		List<List<String>> records = new ArrayList<List<String>>();
		if (tableName.equals("Mobile Combustion")) {
			List<MobileCombustionEF> mcData = efData.get(0).getMobileCombustion();
			for (MobileCombustionEF each : mcData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Conversions")) {
			for (Conversions each : conversionsData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Stationary Combustion")) {
			List<StationaryCombustionEF> scData = efData.get(0).getStationaryCombustion();
			for (StationaryCombustionEF each : scData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Refrigerants")) {
			List<RefrigerantsEF> rData = efData.get(0).getRefrigerants();
			for (RefrigerantsEF each : rData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Transport")) {
			List<TransportEF> tData = efData.get(0).getTransport();
			for (TransportEF each : tData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Materials")) {
			List<Materials> tData = efData.get(0).getMaterials();
			for (Materials each : tData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Industry")) {
			List<TransportEF> tData = efData.get(0).getIndustry();
			for (TransportEF each : tData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Commodity")) {
			List<TransportEF> tData = efData.get(0).getCommodity();
			for (TransportEF each : tData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Samples")) {
			List<TransportEF> tData = efData.get(0).getSamples();
			for (TransportEF each : tData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else if (tableName.equals("Purchased Electricity")) {
			List<PurchasedElectricityEF> pData = efData.get(0).getPurchasedElectricity();
			for (PurchasedElectricityEF each : pData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);

			}

		} else {
			if (tableName.equals("Facility")) {
				List<FacilityInformation> fData = getBusinessByCompany(companyId).getFacilityInformation();
				for (FacilityInformation each : fData) {
					List<String> list = new ArrayList<>();
					Collections.addAll(list, each.getFacilityID(), each.getGridRegion());
					records.add(list);
				}
			} else if (tableName.equals("Custom_EF")) {
				List<CustomEmissionFactors> cData = getBusinessByCompany(companyId).getCustomEmissionFactors();
				for (CustomEmissionFactors each : cData) {
					List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
					records.add(list);
				}
			} else {
				System.out.print("\n\nTable Not Found: " + tableName + "\n\n");
			}
		}
		return records;

	}

}
