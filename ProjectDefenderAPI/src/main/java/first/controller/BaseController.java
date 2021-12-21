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
import first.model.EmissionFactor.MobileCombustionEF;
import first.model.EmissionFactor.PurchasedElectricityEF;
import first.model.EmissionFactor.RefrigerantsEF;
import first.model.EmissionFactor.StationaryCombustionEF;
import first.model.EmissionFactor.TransportEF;
import first.model.ScopeUserData;

public class BaseController {
	static List<EmissionFactor> efData;
	static List<Business> businessData;
//	static List<Dropdown> dropdownData;
	static List<Conversions> conversionsData;
//	static List<Users> userData;
	static List<ScopeUserData> sudData;

	public List<List<String>> getTableData(String tableName) {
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
		} else if (tableName.equals("Purchased Electricity")) {
			List<PurchasedElectricityEF> pData = efData.get(0).getPurchasedElectricity();
			for (PurchasedElectricityEF each : pData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);

			}

		} else if (tableName.equals("Facility")) {
			List<FacilityInformation> fData = businessData.get(0).getFacilityInformation();
			for (FacilityInformation each : fData) {
				List<String> list = new ArrayList<>();
				Collections.addAll(list, each.getFacilityID(), each.getGridRegion());
				records.add(list);

			}
		} else if (tableName.equals("Custom_EF")) {
			List<CustomEmissionFactors> cData = businessData.get(0).getCustomEmissionFactors();
			for (CustomEmissionFactors each : cData) {
				List<String> list = Arrays.asList(each.toString().split("\\s*\\$\\$\\s*"));
				records.add(list);
			}
		} else {
			System.out.print("\n\nTable Not Found: " + tableName + "\n\n");
		}
		return records;

	}

}
