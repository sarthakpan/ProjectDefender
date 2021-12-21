package first.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import first.formule.MobileCombustionFormule;
import first.formule.PurchasedFormule;
import first.formule.RefrigerantsFormule;
import first.formule.StationaryCombustionFormule;
import first.formule.TransportationFormule;
import first.model.Business;
import first.model.Business.CustomEmissionFactors;
import first.model.Business.FacilityInformation;
import first.model.Business.InventoryData;
import first.model.Dropdown;
import first.model.EmissionFactor.RefrigerantsEF;
import first.model.ScopeUserData;
import first.model.ScopeUserData.MobileCombustionUD;
import first.model.ScopeUserData.PurchasedElectricityUD;
import first.model.ScopeUserData.RefrigerantsUD;
import first.model.ScopeUserData.StationaryCombustionUD;
import first.model.ScopeUserData.TransportUD;
import first.model.Users;
import first.repository.BusinessRepository;
import first.repository.DropdownRepository;
import first.repository.ScopeUserDataRepository;
import first.repository.UsersRepository;
import first.service.ScopeUserDataServices;
import first.service.UsersServices;

@CrossOrigin(origins = "http://localhost:8088")
@RestController
@RequestMapping("/api")
public class DataController extends BaseController {
	private final UsersServices usersServices;
	private final ScopeUserDataServices scopeServices;

	public DataController(UsersServices usersServices, ScopeUserDataServices scopeServices) {
		this.usersServices = usersServices;
		this.scopeServices = scopeServices;
	}

	@Autowired
	BusinessRepository BusinessRepository;
	@Autowired
	UsersRepository UsersRepository;
	@Autowired
	ScopeUserDataRepository ScopeUserDataRepository;
	@Autowired
	DropdownRepository DropdownRepository;

	@GetMapping("/test")
	public ResponseEntity<String> test() {
		return new ResponseEntity<String>("It's working...!", HttpStatus.OK);
	}

	@GetMapping("/business")
	public ResponseEntity<List<Business>> getAllBusiness(@RequestParam(required = false) String companyId) {
		try {
			businessData = new ArrayList<Business>();
			if (companyId == null)
				BusinessRepository.findAll().forEach(businessData::add);
			else
				BusinessRepository.findByCompanyId(companyId).forEach(businessData::add);

			if (businessData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(businessData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/business/inventorydata/{companyId}")
	public ResponseEntity<Business> updateInventory(@PathVariable("companyId") String companyId,
			@RequestBody InventoryData reqData) {
		List<Business> bdata = BusinessRepository.findByCompanyId(companyId);

		if (bdata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Business B = bdata.get(0);
			List<InventoryData> I = B.getInventoryData();
			I.add(reqData);
			B.setInventoryData(I);
			BusinessRepository.save(B);
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}

	@PutMapping("/business/facilityinfo/{companyId}")
	public ResponseEntity<Business> updateFacilityInfo(@PathVariable("companyId") String companyId,
			@RequestBody FacilityInformation reqData) {
		List<Business> bdata = BusinessRepository.findByCompanyId(companyId);

		if (bdata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Business B = bdata.get(0);
			List<FacilityInformation> I = B.getFacilityInformation();
			I.add(reqData);
			B.setFacilityInformation(I);
			BusinessRepository.save(B);
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}

	@PutMapping("/business/customef/{companyId}")
	public ResponseEntity<Business> updateCustomeEF(@PathVariable("companyId") String companyId,
			@RequestBody CustomEmissionFactors reqData) {
		List<Business> bdata = BusinessRepository.findByCompanyId(companyId);

		if (bdata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Business B = bdata.get(0);
			List<CustomEmissionFactors> I = B.getCustomEmissionFactors();
			I.add(reqData);
			B.setCustomEmissionFactors(I);
			BusinessRepository.save(B);
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}

	@GetMapping("/user")
	public ResponseEntity<List<Users>> getAllUser(@RequestParam(required = false) String userId,
			@RequestParam(required = false) String companyId) {
		try {
			List<Users> userData = new ArrayList<Users>();
			if (userId == null && companyId == null)
				UsersRepository.findAll().forEach(userData::add);
			else if (userId != null && companyId == null)
				UsersRepository.findByuserId(userId).forEach(userData::add);
			else if (userId == null && companyId != null)
				UsersRepository.findBycompanyId(companyId).forEach(userData::add);

			else {
				for (Users var : UsersRepository.findByuserId(userId)) {
					if ((var.getCompanyId()).equals(companyId)) {
						userData.add(var);
					}
				}
			}

			if (userData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(userData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// cache businessData on user login with userid passed
	// BusinessRepository.findByCompanyId(companyId).forEach(businessData::add);
	@PostMapping("/user")
	public ResponseEntity<Users> addUser(@RequestBody Users user) {
		if (user.getCompanyId() != null && user.getEmailId() != null && user.getPassword() != null) {
			usersServices.addUser(user);
			return ResponseEntity.status(HttpStatus.CREATED).build();
		}
		return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).build();
	}

	@GetMapping("/validateemail")
	public ResponseEntity getcheckEmail(@RequestParam(required = true) String emailId) {
		List<Users> udata = UsersRepository.findByemailId(emailId);
		if (udata.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.singletonMap("isValid", "false"));
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("isValid", "true"));
		}
	}

	@PutMapping("/resetpassword")
	public ResponseEntity getresetpassword(@RequestParam(required = true) String emailId,
			@RequestParam(required = true) String password) {
		List<Users> udata = UsersRepository.findByemailId(emailId);
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			u.setPassword(password);
			UsersRepository.save(u);
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}

	@PutMapping("/resetusername")
	public ResponseEntity resetusername(@RequestParam(required = true) String emailId,
			@RequestParam(required = true) String userName) {
		List<Users> udata = UsersRepository.findByemailId(emailId);
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			u.setUserName(userName);
			UsersRepository.save(u);
			return new ResponseEntity<>(HttpStatus.OK);
		}
	}

	@PutMapping("/updatestatus")
	public ResponseEntity setisApproved(@RequestParam(required = true) String companyId) {
		List<ScopeUserData> sdata = ScopeUserDataRepository.findBycompanyId(companyId);
		if (sdata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			ScopeUserData s = sdata.get(0);
			s.setIsApproved("Yes");
			ScopeUserDataRepository.save(s);
			return new ResponseEntity<>(HttpStatus.OK);
		}

	}

	@GetMapping("/scopeuserdata")
	public ResponseEntity<List<ScopeUserData>> getAllScopeUserData(@RequestParam(required = false) String userId,
			@RequestParam(required = false) String CompanyId) {
		try {
			sudData = new ArrayList<ScopeUserData>();
			if (userId == null && CompanyId == null)
				ScopeUserDataRepository.findAll().forEach(sudData::add);
			else if (userId != null && CompanyId == null)
				ScopeUserDataRepository.findByuserId(userId).forEach(sudData::add);
			else if (userId == null && CompanyId != null)
				ScopeUserDataRepository.findBycompanyId(CompanyId).forEach(sudData::add);

			else {
				for (ScopeUserData var : ScopeUserDataRepository.findByuserId(userId)) {
					if ((var.getCompanyId()).equals(CompanyId)) {
						sudData.add(var);
					}
				}
			}

			if (sudData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(sudData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	public static int toInt(String s) {
		return Integer.parseInt(s);
	}

	public static float toFloat(String s) {
		return Float.parseFloat(s);
	}

	@PostMapping("/scopeuserdata")
	public ResponseEntity<ScopeUserData> addScopedata(@RequestBody ScopeUserData data) throws Exception {

		MobileCombustionUD mobileData = data.getMobileCombustion().get(0);
		MobileCombustionFormule mobj = new MobileCombustionFormule(mobileData.getActType(), mobileData.getFuelSource(),
				mobileData.getVehicleType(), toInt(mobileData.getActAmt()), mobileData.getUnit());
		double co2Factor = mobj.co2Factor();
		double ch4Factor = mobj.ch4Factor();
		double n2oFactor = mobj.n2oFactor();
		mobileData.setCo2(String.valueOf(co2Factor));
		mobileData.setCh4(String.valueOf(ch4Factor));
		mobileData.setN2o(String.valueOf(n2oFactor));
		mobileData.setBiofuelCo2(String.valueOf(mobj.bioCo2Factor()));
		mobileData.setCo2e(String.valueOf(mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
		mobileData.setEfCo2e(String.valueOf(mobj.efFactor(data.getDataset())));
//		System.out.println(mobileData.toString());

		StationaryCombustionUD stationaryData = data.getStationaryCombustion().get(0);
		StationaryCombustionFormule sobj = new StationaryCombustionFormule(stationaryData.getCustomEF(),
				stationaryData.getFuel(), toInt(stationaryData.getAmtFuel()), stationaryData.getUnits());
		co2Factor = sobj.co2Factor();
		ch4Factor = sobj.ch4Factor();
		n2oFactor = sobj.n2oFactor();
		stationaryData.setCo2(String.valueOf(co2Factor));
		stationaryData.setCh4(String.valueOf(ch4Factor));
		stationaryData.setN2o(String.valueOf(n2oFactor));
		stationaryData.setCo2e(String.valueOf(sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
		stationaryData.setBiofuelCo2(String.valueOf(sobj.bioCo2Factor()));
		stationaryData.setEfCo2e(String.valueOf(sobj.efFactor(data.getDataset())));
//		System.out.println(stationaryData.toString());

		TransportUD transportData = data.getTransportation().get(0);
		TransportationFormule tobj = new TransportationFormule(toInt(transportData.getAmtActType()),
				transportData.getEfDataset(), transportData.getActivityType(), transportData.getVehicleType(),
				transportData.getUnit());
		co2Factor = tobj.co2Factor();
		ch4Factor = tobj.ch4Factor();
		n2oFactor = tobj.n2oFactor();
		transportData.setCo2(String.valueOf(co2Factor));
		transportData.setCh4(String.valueOf(ch4Factor));
		transportData.setN2o(String.valueOf(n2oFactor));
		transportData.setBiofuelCo2(String.valueOf(tobj.bioCo2Factor()));
		transportData.setEfCo2e(String.valueOf(tobj.efFactor(data.getDataset())));
//		System.out.println(transportData.toString());

		PurchasedElectricityUD purchasedData = data.getPurchasedElectricity().get(0);
		PurchasedFormule pobj = new PurchasedFormule(toInt(purchasedData.getFacilityId()),
				toInt(purchasedData.getAmtElecConsumption()), purchasedData.getUnits(), purchasedData.getCalcAppr(),
				purchasedData.getTypeEF(), purchasedData.getCustomEF());
		purchasedData.setCo2(String.valueOf(pobj.co2Factor()));
		purchasedData.setCh4(String.valueOf(pobj.ch4Factor()));
		purchasedData.setN2o(String.valueOf(pobj.n2oFactor()));
//		System.out.println(purchasedData.toString());

		RefrigerantsUD refrigerantData = data.getRefrigerants().get(0);
		RefrigerantsFormule robj = new RefrigerantsFormule(toFloat(refrigerantData.getRefInvtryBgnYear()),
				toFloat(refrigerantData.getRefInvtryEndYear()), toFloat(refrigerantData.getRefPurchased()),
				toFloat(refrigerantData.getRefReturnedByUsers()), toFloat(refrigerantData.getRefReturnedRecycling()),
				toFloat(refrigerantData.getRefChargedEquipment()), toFloat(refrigerantData.getRefDelivered()),
				toFloat(refrigerantData.getRefReturnedProducers()), toFloat(refrigerantData.getRefSentRecycling()),
				toFloat(refrigerantData.getRefSentDestruction()), refrigerantData.getRefUsed(),
				toFloat(refrigerantData.getNameplateCap()), toFloat(refrigerantData.getParticalCharge()),
				toFloat(refrigerantData.getFullCharge()));
		refrigerantData.setCo2Equivalent(String.valueOf(robj.factorCalculate()));
		refrigerantData.setRefChargedEquipmentZ(String.valueOf(robj.refCharged()));
//		System.out.println(refrigerantData.toString());

		ScopeUserData sudobj = new ScopeUserData(data.getUserId(), data.getCompanyId(), data.getYear(),
				data.getDataset(), Arrays.asList(stationaryData), Arrays.asList(mobileData),
				Arrays.asList(refrigerantData), Arrays.asList(purchasedData), Arrays.asList(transportData),
				data.getIsApproved());
		scopeServices.addScopeUserData(sudobj);

		return ResponseEntity.status(HttpStatus.CREATED).build();

	}

	@GetMapping("/dropdown")
	public ResponseEntity<List<Dropdown>> getAllDropdown() {
		try {
			List<Dropdown> dropdownData = new ArrayList<Dropdown>();

			DropdownRepository.findAll().forEach(dropdownData::add);

			List<String> refCommonName = new ArrayList<String>();
			for (RefrigerantsEF refData : efData.get(0).getRefrigerants()) {
				refCommonName.add(refData.getCommonName());
			}
			dropdownData.get(0).setRefCommonName(refCommonName);

			if (dropdownData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(dropdownData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}