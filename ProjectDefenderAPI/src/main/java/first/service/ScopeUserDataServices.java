package first.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import first.model.Business;
import first.model.Business.FacilityInformation;
import first.model.Company;
import first.model.ScopeUserData;
import first.repository.BusinessRepository;
import first.repository.CompanyRepository;
import first.repository.ScopeUserDataRepository;

@Transactional
@Service
public class ScopeUserDataServices {
	private final ScopeUserDataRepository scopeUserDataRepository;

	@Autowired
	MongoTemplate mongoTemplate;
	@Autowired
	CompanyRepository CompanyRepository;
	@Autowired
	BusinessRepository BusinessRepository;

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

	public Map<String, Object> getSummaryByFacility(List<ScopeUserData> data) {
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		for (ScopeUserData each : data) {
			if (!each.getStatus().equals("Approved")) {
				continue;
			}
			double stationaryCombustion = 0.0, mobileCombustion = 0.0, refrigerant = 0.0,
					purchasedElectricityLocationBased = 0.0, purchasedElectricityMarketBased = 0.0,
					purchasedElectricityHeatSteam = 0.0, transportationPurchasedGoodsAndServices = 0.0,
					transportationCapitalGoods = 0.0, transportationFuelAndEnergy = 0.0, transportationWaste = 0.0,
					transportationUpstreamLeasedAssets = 0.0, transportationDownstream = 0.0,
					transportationProcessingOfSoldProducts = 0.0, transportationUseOfSoldProducts = 0.0,
					transportationTreatmentOfSoldProducts = 0.0, transportationDownstreamLeasedAssets = 0.0,
					transportationFranchises = 0.0, transportationInvestments = 0.0, transportationUpstream = 0.0,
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

				transportationPurchasedGoodsAndServices = toFloat(result.get("Purchased Goods and Services"));
				transportationCapitalGoods = toFloat(result.get("Capital Goods"));
				transportationFuelAndEnergy = toFloat(
						result.get("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"));
				transportationUpstream = toFloat(result.get("Upstream T&D"));
				transportationWaste = toFloat(result.get("Waste Generated in Operations"));
				transportationBusinessTravel = toFloat(result.get("Business Travel"));
				transportationEmployeeCommute = toFloat(result.get("Employee Commute"));
				transportationUpstreamLeasedAssets = toFloat(result.get("Upstream Leased Assets"));
				transportationDownstream = toFloat(result.get("Downstream Transportation and Distribution"));
				transportationProcessingOfSoldProducts = toFloat(result.get("Processing of Sold Products"));
				transportationUseOfSoldProducts = toFloat(result.get("Use of Sold Products"));
				transportationTreatmentOfSoldProducts = toFloat(result.get("End-of-Life Treatment of Sold Products"));
				transportationDownstreamLeasedAssets = toFloat(result.get("Downstream Leased Assets"));
				transportationFranchises = toFloat(result.get("Franchises"));
				transportationInvestments = toFloat(result.get("Investments"));

				for (int i = 0; i < each.getTransportation().size(); i++) {
					if (each.getTransportation().get(i).getCategory().equals("Purchased Goods and Services"))
						transportationPurchasedGoodsAndServices += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Capital Goods"))
						transportationCapitalGoods += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"))
						transportationFuelAndEnergy += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream T&D"))
						transportationUpstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Waste Generated in Operations"))
						transportationWaste += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Business Travel"))
						transportationBusinessTravel += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Employee Commute"))
						transportationEmployeeCommute += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream Leased Assets"))
						transportationUpstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Downstream Transportation and Distribution"))
						transportationDownstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Processing of Sold Products"))
						transportationProcessingOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Use of Sold Products"))
						transportationUseOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("End-of-Life Treatment of Sold Products"))
						transportationTreatmentOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Downstream Leased Assets"))
						transportationDownstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Franchises"))
						transportationFranchises += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Investments"))
						transportationInvestments += toFloat(each.getTransportation().get(i).getCo2e());

					scope3Biogenic = toFloat(result.get("Scope3 Biogenic"))
							+ toFloat(each.getTransportation().get(i).getBiofuelCo2());
				}

				scope1Biogenic = toFloat(result.get("Scope1 Biogenic"))
						+ toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());

				result.put("Stationary combustion", toString(stationaryCombustion));
				result.put("Mobile combustion", toString(mobileCombustion));
				result.put("Refrigerants", toString(refrigerant));
//				result.put("Scope1Total", toString(stationaryCombustion + mobileCombustion + refrigerant));

				result.put("Purchased Electricity - Location Based", toString(purchasedElectricityLocationBased));
				result.put("Purchased Electricity - Market Based", toString(purchasedElectricityMarketBased));
				result.put("Heat/Steam", toString(purchasedElectricityHeatSteam));
//				result.put("Scope2 Total Location Based + Heat/Steam",
//						toString(purchasedElectricityLocationBased + purchasedElectricityHeatSteam));
//				result.put("Scope2 Total Market Based + Heat/Steam",
//						toString(purchasedElectricityMarketBased + purchasedElectricityHeatSteam));

				result.put("Purchased Goods and Services", toString(transportationPurchasedGoodsAndServices));
				result.put("Capital Goods", toString(transportationCapitalGoods));
				result.put("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2",
						toString(transportationFuelAndEnergy));
				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Waste Generated in Operations", toString(transportationWaste));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));
				result.put("Upstream Leased Assets", toString(transportationUpstreamLeasedAssets));
				result.put("Downstream Transportation and Distribution", toString(transportationDownstream));
				result.put("Processing of Sold Products", toString(transportationProcessingOfSoldProducts));
				result.put("Use of Sold Products", toString(transportationUseOfSoldProducts));
				result.put("End-of-Life Treatment of Sold Products", toString(transportationTreatmentOfSoldProducts));
				result.put("Downstream Leased Assets", toString(transportationDownstreamLeasedAssets));
				result.put("Franchises", toString(transportationFranchises));
				result.put("Investments", toString(transportationInvestments));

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

//				transportationPurchasedGoodsAndServices = toFloat(result.get("Purchased Goods and Services"));
//				transportationCapitalGoods = toFloat(result.get("Capital Goods"));
//				transportationFuelAndEnergy = toFloat(
//						result.get("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"));
//				transportationUpstream = toFloat(result.get("Upstream T&D"));
//				transportationWaste = toFloat(result.get("Waste Generated in Operations"));
//				transportationBusinessTravel = toFloat(result.get("Business Travel"));
//				transportationEmployeeCommute = toFloat(result.get("Employee Commute"));
//				transportationUpstreamLeasedAssets = toFloat(result.get("Upstream Leased Assets"));
//				transportationDownstream = toFloat(result.get("Downstream Transportation and Distribution"));
//				transportationProcessingOfSoldProducts = toFloat(result.get("Processing of Sold Products"));
//				transportationUseOfSoldProducts = toFloat(result.get("Use of Sold Products"));
//				transportationTreatmentOfSoldProducts = toFloat(result.get("End-of-Life Treatment of Sold Products"));
//				transportationDownstreamLeasedAssets = toFloat(result.get("Downstream Leased Assets"));
//				transportationFranchises = toFloat(result.get("Franchises"));
//				transportationInvestments = toFloat(result.get("Investments"));

				for (int i = 0; i < each.getTransportation().size(); i++) {
					if (each.getTransportation().get(i).getCategory().equals("Purchased Goods and Services"))
						transportationPurchasedGoodsAndServices += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Capital Goods"))
						transportationCapitalGoods += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"))
						transportationFuelAndEnergy += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream T&D"))
						transportationUpstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Waste Generated in Operations"))
						transportationWaste += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Business Travel"))
						transportationBusinessTravel += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Employee Commute"))
						transportationEmployeeCommute += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream Leased Assets"))
						transportationUpstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Downstream Transportation and Distribution"))
						transportationDownstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Processing of Sold Products"))
						transportationProcessingOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Use of Sold Products"))
						transportationUseOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("End-of-Life Treatment of Sold Products"))
						transportationTreatmentOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Downstream Leased Assets"))
						transportationDownstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Franchises"))
						transportationFranchises += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Investments"))
						transportationInvestments += toFloat(each.getTransportation().get(i).getCo2e());

					scope3Biogenic = toFloat(each.getTransportation().get(i).getBiofuelCo2());
				}

				scope1Biogenic = toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());

				result.put("Stationary combustion", toString(stationaryCombustion));
				result.put("Mobile combustion", toString(mobileCombustion));
				result.put("Refrigerants", toString(refrigerant));
//				result.put("Scope1Total", toString(stationaryCombustion + mobileCombustion + refrigerant));

				result.put("Purchased Electricity - Location Based", toString(purchasedElectricityLocationBased));
				result.put("Purchased Electricity - Market Based", toString(purchasedElectricityMarketBased));
				result.put("Heat/Steam", toString(purchasedElectricityHeatSteam));
//				result.put("Scope2 Total Location Based + Heat/Steam",
//						toString(purchasedElectricityLocationBased + purchasedElectricityHeatSteam));
//				result.put("Scope2 Total Market Based + Heat/Steam",
//						toString(purchasedElectricityMarketBased + purchasedElectricityHeatSteam));

				result.put("Purchased Goods and Services", toString(transportationPurchasedGoodsAndServices));
				result.put("Capital Goods", toString(transportationCapitalGoods));
				result.put("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2",
						toString(transportationFuelAndEnergy));
				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Waste Generated in Operations", toString(transportationWaste));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));
				result.put("Upstream Leased Assets", toString(transportationUpstreamLeasedAssets));
				result.put("Downstream Transportation and Distribution", toString(transportationDownstream));
				result.put("Processing of Sold Products", toString(transportationProcessingOfSoldProducts));
				result.put("Use of Sold Products", toString(transportationUseOfSoldProducts));
				result.put("End-of-Life Treatment of Sold Products", toString(transportationTreatmentOfSoldProducts));
				result.put("Downstream Leased Assets", toString(transportationDownstreamLeasedAssets));
				result.put("Franchises", toString(transportationFranchises));
				result.put("Investments", toString(transportationInvestments));

				result.put("Scope1 Biogenic", toString(scope1Biogenic));
				result.put("Scope3 Biogenic", toString(scope3Biogenic));

				map.put(year, result);
			}
		}
		return map;
	}

	public Map<String, Object> getSummary(List<ScopeUserData> data) {
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		for (ScopeUserData each : data) {
			if (!each.getStatus().equals("Approved")) {
				continue;
			}
			double stationaryCombustion = 0.0, mobileCombustion = 0.0, refrigerant = 0.0,
					purchasedElectricityLocationBased = 0.0, purchasedElectricityMarketBased = 0.0,
					purchasedElectricityHeatSteam = 0.0, transportationPurchasedGoodsAndServices = 0.0,
					transportationCapitalGoods = 0.0, transportationFuelAndEnergy = 0.0, transportationWaste = 0.0,
					transportationUpstreamLeasedAssets = 0.0, transportationDownstream = 0.0,
					transportationProcessingOfSoldProducts = 0.0, transportationUseOfSoldProducts = 0.0,
					transportationTreatmentOfSoldProducts = 0.0, transportationDownstreamLeasedAssets = 0.0,
					transportationFranchises = 0.0, transportationInvestments = 0.0, transportationUpstream = 0.0,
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

				transportationPurchasedGoodsAndServices = toFloat(result.get("Purchased Goods and Services"));
				transportationCapitalGoods = toFloat(result.get("Capital Goods"));
				transportationFuelAndEnergy = toFloat(
						result.get("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"));
				transportationUpstream = toFloat(result.get("Upstream T&D"));
				transportationWaste = toFloat(result.get("Waste Generated in Operations"));
				transportationBusinessTravel = toFloat(result.get("Business Travel"));
				transportationEmployeeCommute = toFloat(result.get("Employee Commute"));
				transportationUpstreamLeasedAssets = toFloat(result.get("Upstream Leased Assets"));
				transportationDownstream = toFloat(result.get("Downstream Transportation and Distribution"));
				transportationProcessingOfSoldProducts = toFloat(result.get("Processing of Sold Products"));
				transportationUseOfSoldProducts = toFloat(result.get("Use of Sold Products"));
				transportationTreatmentOfSoldProducts = toFloat(result.get("End-of-Life Treatment of Sold Products"));
				transportationDownstreamLeasedAssets = toFloat(result.get("Downstream Leased Assets"));
				transportationFranchises = toFloat(result.get("Franchises"));
				transportationInvestments = toFloat(result.get("Investments"));

				for (int i = 0; i < each.getTransportation().size(); i++) {
					if (each.getTransportation().get(i).getCategory().equals("Purchased Goods and Services"))
						transportationPurchasedGoodsAndServices += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Capital Goods"))
						transportationCapitalGoods += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"))
						transportationFuelAndEnergy += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream T&D"))
						transportationUpstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Waste Generated in Operations"))
						transportationWaste += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Business Travel"))
						transportationBusinessTravel += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Employee Commute"))
						transportationEmployeeCommute += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream Leased Assets"))
						transportationUpstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Downstream Transportation and Distribution"))
						transportationDownstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Processing of Sold Products"))
						transportationProcessingOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Use of Sold Products"))
						transportationUseOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("End-of-Life Treatment of Sold Products"))
						transportationTreatmentOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Downstream Leased Assets"))
						transportationDownstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Franchises"))
						transportationFranchises += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Investments"))
						transportationInvestments += toFloat(each.getTransportation().get(i).getCo2e());

					scope3Biogenic = toFloat(result.get("Scope3 Biogenic"))
							+ toFloat(each.getTransportation().get(i).getBiofuelCo2());
				}
				scope1Biogenic = toFloat(result.get("Scope1 Biogenic"))
						+ toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());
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

				result.put("Purchased Goods and Services", toString(transportationPurchasedGoodsAndServices));
				result.put("Capital Goods", toString(transportationCapitalGoods));
				result.put("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2",
						toString(transportationFuelAndEnergy));
				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Waste Generated in Operations", toString(transportationWaste));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));
				result.put("Upstream Leased Assets", toString(transportationUpstreamLeasedAssets));
				result.put("Downstream Transportation and Distribution", toString(transportationDownstream));
				result.put("Processing of Sold Products", toString(transportationProcessingOfSoldProducts));
				result.put("Use of Sold Products", toString(transportationUseOfSoldProducts));
				result.put("End-of-Life Treatment of Sold Products", toString(transportationTreatmentOfSoldProducts));
				result.put("Downstream Leased Assets", toString(transportationDownstreamLeasedAssets));
				result.put("Franchises", toString(transportationFranchises));
				result.put("Investments", toString(transportationInvestments));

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

				for (int i = 0; i < each.getTransportation().size(); i++) {
					if (each.getTransportation().get(i).getCategory().equals("Purchased Goods and Services"))
						transportationPurchasedGoodsAndServices += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Capital Goods"))
						transportationCapitalGoods += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2"))
						transportationFuelAndEnergy += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream T&D"))
						transportationUpstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Waste Generated in Operations"))
						transportationWaste += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Business Travel"))
						transportationBusinessTravel += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Employee Commute"))
						transportationEmployeeCommute += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Upstream Leased Assets"))
						transportationUpstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("Downstream Transportation and Distribution"))
						transportationDownstream += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Processing of Sold Products"))
						transportationProcessingOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Use of Sold Products"))
						transportationUseOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory()
							.equals("End-of-Life Treatment of Sold Products"))
						transportationTreatmentOfSoldProducts += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Downstream Leased Assets"))
						transportationDownstreamLeasedAssets += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Franchises"))
						transportationFranchises += toFloat(each.getTransportation().get(i).getCo2e());
					else if (each.getTransportation().get(i).getCategory().equals("Investments"))
						transportationInvestments += toFloat(each.getTransportation().get(i).getCo2e());

					scope3Biogenic = toFloat(each.getTransportation().get(i).getBiofuelCo2());
				}
				scope1Biogenic = toFloat(each.getStationaryCombustion().getBiofuelCo2())
						+ toFloat(each.getMobileCombustion().getBiofuelCo2());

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

				result.put("Purchased Goods and Services", toString(transportationPurchasedGoodsAndServices));
				result.put("Capital Goods", toString(transportationCapitalGoods));
				result.put("Fuel- and Energy-Related Activities Not Included in Scope 1 or Scope 2",
						toString(transportationFuelAndEnergy));
				result.put("Upstream T&D", toString(transportationUpstream));
				result.put("Waste Generated in Operations", toString(transportationWaste));
				result.put("Business Travel", toString(transportationBusinessTravel));
				result.put("Employee Commute", toString(transportationEmployeeCommute));
				result.put("Upstream Leased Assets", toString(transportationUpstreamLeasedAssets));
				result.put("Downstream Transportation and Distribution", toString(transportationDownstream));
				result.put("Processing of Sold Products", toString(transportationProcessingOfSoldProducts));
				result.put("Use of Sold Products", toString(transportationUseOfSoldProducts));
				result.put("End-of-Life Treatment of Sold Products", toString(transportationTreatmentOfSoldProducts));
				result.put("Downstream Leased Assets", toString(transportationDownstreamLeasedAssets));
				result.put("Franchises", toString(transportationFranchises));
				result.put("Investments", toString(transportationInvestments));

				result.put("Scope1 Biogenic", toString(scope1Biogenic));
				result.put("Scope3 Biogenic", toString(scope3Biogenic));

//				System.out.println(transportationPurchasedGoodsAndServices);
//				System.out.println(result);

				map.put(year, result);
			}
		}
		return map;
	}

	public Map<String, Object> summary(String companyId) {
		List<ScopeUserData> data = scopeUserDataRepository.findBycompanyId(companyId);

		return getSummary(data);
	}

	public Map<String, Object> supersummary(String parentCompanyName) {
		List<ScopeUserData> data = scopeUserDataRepository.findByparentCompanyName(parentCompanyName);
		Map<String, Object> result = new LinkedHashMap<String, Object>();
		result.put("All", getSummary(data));

		List<Company> companies = CompanyRepository.findByparentCompanyName(parentCompanyName);
		for (Company comp : companies) {
			List<ScopeUserData> scdata = scopeUserDataRepository.findBycompanyId(comp.getId());
			result.put(comp.getName(), getSummary(scdata));
		}

		return result;
	}

	public Map<String, Object> supersummaryFacility(String parentCompanyName) {
		Map<String, Object> result = new LinkedHashMap<String, Object>();
		List<Company> companies = CompanyRepository.findByparentCompanyName(parentCompanyName);
		for (Company comp : companies) {
			Business bData = BusinessRepository.findByCompanyId(comp.getId());
			List<FacilityInformation> fData = bData.getFacilityInformation();
			Map<String, Object> facility = new LinkedHashMap<String, Object>();
			for (FacilityInformation f : fData) {
				List<ScopeUserData> scdata = scopeUserDataRepository.findByFacilityNameAndCompanyId(f.getFacilityID(),
						comp.getId());
				facility.put(f.getFacilityID(), getSummaryByFacility(scdata));
			}
			result.put(comp.getName(), facility);
		}
		return result;
	}
}
