package first.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import first.model.ScopeUserData;
import first.repository.ScopeUserDataRepository;

@Transactional
@Service
public class ScopeUserDataServices {
	private final ScopeUserDataRepository scopeUserDataRepository;

	@Autowired
	MongoTemplate mongoTemplate;

	public void addScopeUserData(ScopeUserData scopeUserData) {
		scopeUserDataRepository.insert(scopeUserData);
	}

	public ScopeUserDataServices(ScopeUserDataRepository scopeUserDataRepository) {
		this.scopeUserDataRepository = scopeUserDataRepository;
	}

	public List<ScopeUserData> getAllScopeUserData() {
		return scopeUserDataRepository.findAll();
	}

	public static float toFloat(String s) {
		return Float.parseFloat(s);
	}

	public static String toString(double s) {
		return BigDecimal.valueOf(s).toPlainString();
	}

	public Map<String, Object> summary(String companyId) {
		List<ScopeUserData> data = scopeUserDataRepository.findBycompanyId(companyId);

		Map<String, Object> map = new LinkedHashMap<String, Object>();
		for (ScopeUserData each : data) {
			double stationaryCombustion = 0.0, mobileCombustion = 0.0, refrigerant = 0.0,
					purchasedElectricityLocationBased = 0.0, purchasedElectricityMarketBased = 0.0,
					purchasedElectricityHeatSteam = 0.0, transportationUpstream = 0.0,
					transportationBusinessTravel = 0.0, transportationEmployeeCommute = 0.0, scope1Biogenic = 0.0,
					scope3Biogenic = 0.0;
			String year;
			LinkedHashMap<String, String> result = new LinkedHashMap<String, String>();
			year = each.getYear();
			if (map.containsKey(year)) {
				result = (LinkedHashMap<String, String>) map.get(year);

				stationaryCombustion = toFloat(result.get("Stationary combustion"))
						+ toFloat(each.getStationaryCombustion().getCo2e());
				mobileCombustion = toFloat(result.get("Mobile combustion"))
						+ toFloat(each.getMobileCombustion().getCo2e());
				refrigerant = toFloat(result.get("Refrigerants")) + toFloat(each.getRefrigerants().getCo2Equivalent());

				purchasedElectricityLocationBased = toFloat(result.get("Purchased Electricity - Location Based"));
				purchasedElectricityMarketBased = toFloat(result.get("Purchased Electricity - Market Based"));
				purchasedElectricityHeatSteam = toFloat(result.get("Heat/Steam"));
				if (each.getPurchasedElectricity().getCalcAppr().equals("Purchased Electricity - Location Based"))
					purchasedElectricityLocationBased += toFloat(each.getPurchasedElectricity().getCo2e());
				else if (each.getPurchasedElectricity().getCalcAppr().equals("Purchased Electricity - Market Based"))
					purchasedElectricityMarketBased += toFloat(each.getPurchasedElectricity().getCo2e());
				else if (each.getPurchasedElectricity().getCalcAppr().equals("Heat/Steam"))
					purchasedElectricityHeatSteam += toFloat(each.getPurchasedElectricity().getCo2e());

				transportationUpstream = toFloat(result.get("Upstream T&D"));
				transportationBusinessTravel = toFloat(result.get("Business Travel"));
				transportationEmployeeCommute = toFloat(result.get("Employee Commute"));
				if (each.getTransportation().getCategory().equals("Upstream T&D"))
					transportationUpstream += toFloat(each.getTransportation().getCo2e());
				else if (each.getTransportation().getCategory().equals("Business Travel"))
					transportationBusinessTravel += toFloat(each.getTransportation().getCo2e());
				else if (each.getTransportation().getCategory().equals("Employee Commute"))
					transportationEmployeeCommute += toFloat(each.getTransportation().getCo2e());

				scope1Biogenic = toFloat(result.get("Scope1 Biogenic"))
						+ toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());
				scope3Biogenic = toFloat(result.get("Scope3 Biogenic"))
						+ toFloat(each.getTransportation().getBiofuelCo2());

				result.put("Stationary combustion", toString(stationaryCombustion));
				result.put("Mobile combustion", toString(mobileCombustion));
				result.put("Refrigerants", toString(refrigerant));
				result.put("Scope1Total", toString(stationaryCombustion + mobileCombustion + refrigerant));

				result.put("Purchased Electricity - Location Based", toString(purchasedElectricityLocationBased));
				result.put("Purchased Electricity - Market Based", toString(purchasedElectricityMarketBased));
				result.put("Heat/Steam", toString(purchasedElectricityHeatSteam));
				result.put("Scope2 Total Location Based + Heat/Steam",
						toString(purchasedElectricityLocationBased + purchasedElectricityHeatSteam));
				result.put("Scope2 Total Market Based + Heat/Steam",
						toString(purchasedElectricityMarketBased + purchasedElectricityHeatSteam));

				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));

				result.put("Scope1 Biogenic", toString(scope1Biogenic));
				result.put("Scope3 Biogenic", toString(scope3Biogenic));

				map.put(year, result);
			} else {
				stationaryCombustion = toFloat(each.getStationaryCombustion().getCo2e());
				mobileCombustion = toFloat(each.getMobileCombustion().getCo2e());
				refrigerant = toFloat(each.getRefrigerants().getCo2Equivalent());

				if (each.getPurchasedElectricity().getCalcAppr().equals("Purchased Electricity - Location Based"))
					purchasedElectricityLocationBased = toFloat(each.getPurchasedElectricity().getCo2e());
				else if (each.getPurchasedElectricity().getCalcAppr().equals("Purchased Electricity - Market Based"))
					purchasedElectricityMarketBased = toFloat(each.getPurchasedElectricity().getCo2e());
				else if (each.getPurchasedElectricity().getCalcAppr().equals("Heat/Steam"))
					purchasedElectricityHeatSteam = toFloat(each.getPurchasedElectricity().getCo2e());

				if (each.getTransportation().getCategory().equals("Upstream T&D"))
					transportationUpstream = toFloat(each.getTransportation().getCo2e());
				else if (each.getTransportation().getCategory().equals("Business Travel"))
					transportationBusinessTravel = toFloat(each.getTransportation().getCo2e());
				else if (each.getTransportation().getCategory().equals("Employee Commute"))
					transportationEmployeeCommute = toFloat(each.getTransportation().getCo2e());

				scope1Biogenic = toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());
				scope3Biogenic = toFloat(each.getTransportation().getBiofuelCo2());

				result.put("Stationary combustion", toString(stationaryCombustion));
				result.put("Mobile combustion", toString(mobileCombustion));
				result.put("Refrigerants", toString(refrigerant));
				result.put("Scope1Total", toString(stationaryCombustion + mobileCombustion + refrigerant));

				result.put("Purchased Electricity - Location Based", toString(purchasedElectricityLocationBased));
				result.put("Purchased Electricity - Market Based", toString(purchasedElectricityMarketBased));
				result.put("Heat/Steam", toString(purchasedElectricityHeatSteam));
				result.put("Scope2 Total Location Based + Heat/Steam",
						toString(purchasedElectricityLocationBased + purchasedElectricityHeatSteam));
				result.put("Scope2 Total Market Based + Heat/Steam",
						toString(purchasedElectricityMarketBased + purchasedElectricityHeatSteam));

				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));

				result.put("Scope1 Biogenic", toString(scope1Biogenic));
				result.put("Scope3 Biogenic", toString(scope3Biogenic));

				map.put(year, result);
			}
		}
		return map;
	}
}
