package first.controller;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import first.formule.MobileCombustionFormule;
import first.formule.PurchasedFormule;
import first.formule.RefrigerantsFormule;
import first.formule.StationaryCombustionFormule;
import first.formule.TransportationFormule;
import first.model.Business;
import first.model.Business.CustomEmissionFactors;
import first.model.Business.FacilityInformation;
import first.model.Business.InventoryData;
import first.model.Company;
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
import first.repository.CompanyRepository;
import first.repository.DropdownRepository;
import first.repository.ScopeUserDataRepository;
import first.repository.UsersRepository;
import first.service.ScopeUserDataServices;
import first.service.UsersServices;

@CrossOrigin(origins = "http://192.168.0.102:4200/")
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
	@Autowired
	CompanyRepository CompanyRepository;
	@Autowired
	private JavaMailSender emailSender;

	public void sendEmail(String to, String resetcode) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("sarthakpannew@gmail.com");
		message.setTo(to);
		message.setSubject("Password Reset Code");
		String body = "Hello,\n\n" + "You have requested to reset your password.\n" + "OTP to change your password: "
				+ resetcode + "\n\n"
				+ "Ignore this email if you do remember your password, or you have not made the request.";
		message.setText(body);
		emailSender.send(message);
	}

	public String generateOTP() {
		Random random = new Random();
		String otp = String.valueOf(100000 + random.nextInt(900000));
		return otp;
	}

	@GetMapping("/test")
	public ResponseEntity<String> test() {
		return new ResponseEntity<String>("It's working...!", HttpStatus.OK);
	}

	@GetMapping("/business")
	public ResponseEntity<List<Business>> getAllBusiness(@RequestParam(required = false) String companyId) {
		try {
			List<Business> businessData = new ArrayList<Business>();
			if (companyId == null)
				BusinessRepository.findAll().forEach(businessData::add);
			else
				businessData.add(BusinessRepository.findByCompanyId(companyId));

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
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<InventoryData> iData = bData.getInventoryData();
		if (iData == null) {
			iData = new ArrayList<InventoryData>();
		}
		iData.add(reqData);
		bData.setInventoryData(iData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/business/facilityinfo/{companyId}")
	public ResponseEntity<Business> updateFacilityInfo(@PathVariable("companyId") String companyId,
			@RequestBody FacilityInformation reqData) {
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<FacilityInformation> fData = bData.getFacilityInformation();
		if (fData == null) {
			fData = new ArrayList<FacilityInformation>();
		}
		fData.add(reqData);
		bData.setFacilityInformation(fData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/business/customef/{companyId}")
	public ResponseEntity<Business> updateCustomeEF(@PathVariable("companyId") String companyId,
			@RequestBody CustomEmissionFactors reqData) {
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<CustomEmissionFactors> cData = bData.getCustomEmissionFactors();
		if (cData == null) {
			cData = new ArrayList<CustomEmissionFactors>();
		}
		cData.add(reqData);
		bData.setCustomEmissionFactors(cData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/inventorydata")
	public ResponseEntity<Business> deleteInventory(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<InventoryData> iData = bData.getInventoryData();

		iData.removeIf(obj -> obj.getId().equals(id));

		bData.setInventoryData(iData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/facilityinfo")
	public ResponseEntity<Business> deleteFacility(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<FacilityInformation> fData = bData.getFacilityInformation();

		fData.removeIf(obj -> obj.getId().equals(id));

		bData.setFacilityInformation(fData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/customef")
	public ResponseEntity<Business> deleteCustomeEF(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
		Business bData = BusinessRepository.findByCompanyId(companyId);

		List<CustomEmissionFactors> cData = bData.getCustomEmissionFactors();

		cData.removeIf(obj -> obj.getId().equals(id));

		bData.setCustomEmissionFactors(cData);
		BusinessRepository.save(bData);
		businessData.clear();
		BusinessRepository.findAll().forEach(businessData::add);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/user")
	public ResponseEntity<List<Users>> getAllUser(@RequestParam(required = false) String userId,
			@RequestParam(required = false) String companyId) {
		try {
			List<Users> userData = new ArrayList<Users>();
			if (userId == null && companyId == null)
				UsersRepository.findAll().forEach(userData::add);
			else if (userId != null && companyId == null)
				userData.add(UsersRepository.findById(userId).get());
			else if (userId == null && companyId != null)
				UsersRepository.findBycompanyId(companyId).forEach(userData::add);

			else {
				userData.add(UsersRepository.findByIdAndCompanyId(userId, companyId));
//				for (Users var : UsersRepository.findById(userId)) {
//					if ((var.getCompanyId()).equals(companyId)) {
//						userData.add(var);
//					}
//				}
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

	@GetMapping("/login")
	public ResponseEntity<Object> validateLogin(@RequestParam(required = true) String emailId,
			@RequestParam(required = true) String password) {
		try {
			Users user = UsersRepository.findByEmailIdAndPassword(emailId, password);

			if (user == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			} else {
				return new ResponseEntity<>(user, HttpStatus.OK);
			}
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	// cache businessData on user login with userid passed
	// BusinessRepository.findByCompanyId(companyId).forEach(businessData::add);
	@PostMapping("/user")
	public ResponseEntity<Object> addUser(@RequestBody Users user) {
		if (user.getCompanyId() != null && user.getEmailId() != null && user.getPassword() != null) {
			if (UsersRepository.existsByemailId(user.getEmailId()))
				return ResponseEntity.status(HttpStatus.CONFLICT).body("emailid");
			usersServices.addUser(user);
			return new ResponseEntity<Object>(user, HttpStatus.CREATED);
		}
		return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).build();
	}

	@PutMapping("/userupdate")
	public ResponseEntity<Object> updateUser(@RequestBody Map<String, String> reqData) {
		List<Users> udata = UsersRepository.findByemailId(reqData.get("emailId"));
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			u.setName(reqData.get("name"));
			u.setPhoneNumber(reqData.get("phno"));
			UsersRepository.save(u);
			return new ResponseEntity<>(u, HttpStatus.OK);
		}
	}

	@GetMapping("/validateemail")
	public ResponseEntity checkEmail(@RequestParam(required = true) String emailId) {
		boolean udata = UsersRepository.existsByemailId(emailId);
		if (!udata) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
			String otp = generateOTP();
			sendEmail(emailId, otp);
			return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("Otp", otp));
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
			return new ResponseEntity<>(u, HttpStatus.OK);
		}
	}

	@PutMapping("/changepassword")
	public ResponseEntity getresetpassword(@RequestParam(required = true) String emailId,
			@RequestBody Map<String, String> passData) {
		List<Users> udata = UsersRepository.findByemailId(emailId);
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			if (u.getPassword().equals(passData.get("oldpassword"))) {
				u.setPassword(passData.get("newpassword"));
				UsersRepository.save(u);
				return ResponseEntity.status(HttpStatus.OK).body(Collections.singletonMap("status", "true"));
			} else {
				return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Collections.singletonMap("status", "false"));
			}
		}
	}

//	@PutMapping("/resetusername")
//	public ResponseEntity resetusername(@RequestParam(required = true) String emailId,
//			@RequestParam(required = true) String userName) {
//		List<Users> udata = UsersRepository.findByemailId(emailId);
//		if (udata.isEmpty()) {
//			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//		} else {
//			Users u = udata.get(0);
//			u.setUserName(userName);
//			UsersRepository.save(u);
//			return new ResponseEntity<>(HttpStatus.OK);
//		}
//	}

	@PutMapping("/scopeuserdata")
	public ResponseEntity setisApproved(@RequestParam(required = true) String Id,
			@RequestBody Map<String, Object> reqData) {
		Optional<ScopeUserData> sdata = ScopeUserDataRepository.findById(Id);
		if (sdata.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
			ScopeUserData s = sdata.get();
			s.setStatus((String) reqData.get("status"));
			s.setMessage((String) reqData.get("message"));
			ScopeUserDataRepository.save(s);
			return ResponseEntity.status(HttpStatus.OK).build();
		}

	}

	@GetMapping("/scopeuserdata")
	public ResponseEntity<List<ScopeUserData>> getAllScopeUserData(@RequestParam(required = false) String userId,
			@RequestParam(required = false) String CompanyId) {
		try {
//			System.out.println(ScopeUserDataRepository.findAll());
			List<ScopeUserData> sudData = new ArrayList<ScopeUserData>();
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

	public static String toString(double s) {
		return BigDecimal.valueOf(s).toPlainString();
	}

	@PostMapping("/scopeuserdata")
	public ResponseEntity<ScopeUserData> addScopedata(@RequestBody ScopeUserData data) throws Exception {
		double co2Factor, ch4Factor, n2oFactor;
		String companyId = data.getCompanyId();
		String facilityName = data.getFacilityName();
		MobileCombustionUD mobileData = data.getMobileCombustion();
		if (mobileData.getActType() != null && !mobileData.getActType().equals("")) {
			MobileCombustionFormule mobj = new MobileCombustionFormule(mobileData.getActType(),
					mobileData.getFuelSource(), mobileData.getVehicleType(), toInt(mobileData.getActAmt()),
					mobileData.getUnit(), companyId);
			co2Factor = mobj.co2Factor();
			ch4Factor = mobj.ch4Factor();
			n2oFactor = mobj.n2oFactor();
			mobileData.setCo2(toString(co2Factor));
			mobileData.setCh4(toString(ch4Factor));
			mobileData.setN2o(toString(n2oFactor));
			mobileData.setBiofuelCo2(toString(mobj.bioCo2Factor()));
			mobileData.setCo2e(toString(mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			mobileData.setEfCo2e(toString(mobj.efFactor(data.getDataset())));
//			System.out.println(mobileData.toString());
		} else {
			mobileData = new MobileCombustionUD();
		}

		StationaryCombustionUD stationaryData = data.getStationaryCombustion();
		if (stationaryData.getFuel() != null && !stationaryData.getFuel().equals("")) {
			StationaryCombustionFormule sobj = new StationaryCombustionFormule(stationaryData.getCustomEF(),
					stationaryData.getFuel(), toInt(stationaryData.getAmtFuel()), stationaryData.getUnits(), companyId);
			co2Factor = sobj.co2Factor();
			ch4Factor = sobj.ch4Factor();
			n2oFactor = sobj.n2oFactor();
			stationaryData.setCo2(toString(co2Factor));
			stationaryData.setCh4(toString(ch4Factor));
			stationaryData.setN2o(toString(n2oFactor));
			stationaryData.setCo2e(toString(sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			stationaryData.setBiofuelCo2(toString(sobj.bioCo2Factor()));
			stationaryData.setEfCo2e(toString(sobj.efFactor(data.getDataset())));
//			System.out.println(stationaryData.toString());
		} else {
			stationaryData = new StationaryCombustionUD();
		}

		List<TransportUD> transportData = data.getTransportation();
//		System.out.println(transportData);
		if (transportData.get(0).getCategory() != null && !transportData.get(0).getCategory().equals("")) {
			for (int i = 0; i < transportData.size(); i++) {
				if (transportData.get(i).getCategory().equals("End-of-Life Treatment of Sold Products")
						|| transportData.get(i).getCategory().equals("Waste Generated in Operations")) {
					TransportationFormule tobj = new TransportationFormule(0, transportData.get(i).getEfDataset(),
							transportData.get(i).getActivityType(), transportData.get(i).getVehicleType(),
							transportData.get(i).getUnit(), companyId);
					transportData.get(i)
							.setCo2e(toString(tobj.Co2eFactorMat(toInt(transportData.get(i).getAmtRyc()),
									toInt(transportData.get(i).getAmtLfl()), toInt(transportData.get(i).getAmtComb()),
									toInt(transportData.get(i).getAmtComp()), toInt(transportData.get(i).getAmtADd()),
									toInt(transportData.get(i).getAmtADw()))));
				} else {

					TransportationFormule tobj = new TransportationFormule(toInt(transportData.get(i).getAmtActType()),
							transportData.get(i).getEfDataset(), transportData.get(i).getActivityType(),
							transportData.get(i).getVehicleType(), transportData.get(i).getUnit(), companyId);
					co2Factor = tobj.co2Factor();
					ch4Factor = tobj.ch4Factor();
					n2oFactor = tobj.n2oFactor();
//				System.out.println(co2Factor);
					transportData.get(i).setCo2(toString(co2Factor));
					transportData.get(i).setCh4(toString(ch4Factor));
					transportData.get(i).setN2o(toString(n2oFactor));
					transportData.get(i)
							.setCo2e(toString(tobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
					transportData.get(i).setBiofuelCo2(toString(tobj.bioCo2Factor()));
					transportData.get(i).setEfCo2e(toString(tobj.efFactor(data.getDataset())));
//			System.out.println(transportData.toString());
				}
			}
		} else {
			transportData.add(new TransportUD());
		}

		PurchasedElectricityUD purchasedData = data.getPurchasedElectricity();
		if (purchasedData.getCalcAppr() != null && !purchasedData.getCalcAppr().equals("")) {
			PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
					toInt(purchasedData.getAmtElecConsumption()), purchasedData.getUnits(), purchasedData.getCalcAppr(),
					purchasedData.getTypeEF(), purchasedData.getCustomEF(), companyId);
			co2Factor = pobj.co2Factor();
			ch4Factor = pobj.ch4Factor();
			n2oFactor = pobj.n2oFactor();
			purchasedData.setCo2(toString(co2Factor));
			purchasedData.setCh4(toString(ch4Factor));
			purchasedData.setN2o(toString(n2oFactor));
			purchasedData.setCo2e(toString(pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			purchasedData.setEfCo2e(toString(pobj.purchased_EF(data.getDataset())));
//			System.out.println(purchasedData.toString());
		} else {
			purchasedData = new PurchasedElectricityUD();
		}

		RefrigerantsUD refrigerantData = data.getRefrigerants();
		if (refrigerantData.getRefUsed() != null && !refrigerantData.getRefUsed().equals("")) {
			RefrigerantsFormule robj = new RefrigerantsFormule(toFloat(refrigerantData.getRefInvtryBgnYear()),
					toFloat(refrigerantData.getRefInvtryEndYear()), toFloat(refrigerantData.getRefPurchased()),
					toFloat(refrigerantData.getRefReturnedByUsers()),
					toFloat(refrigerantData.getRefReturnedRecycling()),
					toFloat(refrigerantData.getRefChargedEquipment()), toFloat(refrigerantData.getRefDelivered()),
					toFloat(refrigerantData.getRefReturnedProducers()), toFloat(refrigerantData.getRefSentRecycling()),
					toFloat(refrigerantData.getRefSentDestruction()), refrigerantData.getRefUsed(),
					toFloat(refrigerantData.getNameplateCap()), toFloat(refrigerantData.getParticalCharge()),
					toFloat(refrigerantData.getFullCharge()), companyId);
			refrigerantData.setCo2Equivalent(String.valueOf(robj.factorCalculate()));
			refrigerantData.setRefChargedEquipmentZ(String.valueOf(robj.refCharged()));
//			System.out.println(refrigerantData.toString());
		} else {
			refrigerantData = new RefrigerantsUD();
		}

		ScopeUserData sudobj = new ScopeUserData(data.getUserId(), data.getCompanyId(), data.getParentCompanyName(),
				data.getTimestamp(), data.getNameOfCreator(), data.getYear(), data.getDataset(), facilityName,
				stationaryData, mobileData, refrigerantData, purchasedData, transportData, data.getStatus(),
				data.getMessage());
		scopeServices.addScopeUserData(sudobj);

		return ResponseEntity.status(HttpStatus.CREATED).build();

	}

	@PutMapping("/scopeuserdataupdate")
	public ResponseEntity<ScopeUserData> updateScopedata(@RequestParam(required = true) String Id,
			@RequestBody ScopeUserData data) throws Exception {
		double co2Factor, ch4Factor, n2oFactor;
		String companyId = data.getCompanyId();
		String facilityName = data.getFacilityName();
		MobileCombustionUD mobileData = data.getMobileCombustion();
		if (!mobileData.getActType().equals("")) {
			MobileCombustionFormule mobj = new MobileCombustionFormule(mobileData.getActType(),
					mobileData.getFuelSource(), mobileData.getVehicleType(), toInt(mobileData.getActAmt()),
					mobileData.getUnit(), companyId);
			co2Factor = mobj.co2Factor();
			ch4Factor = mobj.ch4Factor();
			n2oFactor = mobj.n2oFactor();
			mobileData.setCo2(toString(co2Factor));
			mobileData.setCh4(toString(ch4Factor));
			mobileData.setN2o(toString(n2oFactor));
			mobileData.setBiofuelCo2(toString(mobj.bioCo2Factor()));
			mobileData.setCo2e(toString(mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			mobileData.setEfCo2e(toString(mobj.efFactor(data.getDataset())));
//			System.out.println(mobileData.toString());
		} else {
			mobileData = new MobileCombustionUD();
		}

		StationaryCombustionUD stationaryData = data.getStationaryCombustion();
		if (!stationaryData.getFuel().equals("")) {
			StationaryCombustionFormule sobj = new StationaryCombustionFormule(stationaryData.getCustomEF(),
					stationaryData.getFuel(), toInt(stationaryData.getAmtFuel()), stationaryData.getUnits(), companyId);
			co2Factor = sobj.co2Factor();
			ch4Factor = sobj.ch4Factor();
			n2oFactor = sobj.n2oFactor();
			stationaryData.setCo2(toString(co2Factor));
			stationaryData.setCh4(toString(ch4Factor));
			stationaryData.setN2o(toString(n2oFactor));
			stationaryData.setCo2e(toString(sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			stationaryData.setBiofuelCo2(toString(sobj.bioCo2Factor()));
			stationaryData.setEfCo2e(toString(sobj.efFactor(data.getDataset())));
//			System.out.println(stationaryData.toString());
		} else {
			stationaryData = new StationaryCombustionUD();
		}

		List<TransportUD> transportData = data.getTransportation();
		if (!transportData.get(0).getCategory().equals("")) {
			for (int i = 0; i < transportData.size(); i++) {
				TransportationFormule tobj = new TransportationFormule(toInt(transportData.get(i).getAmtActType()),
						transportData.get(i).getEfDataset(), transportData.get(i).getActivityType(),
						transportData.get(i).getVehicleType(), transportData.get(i).getUnit(), companyId);
				co2Factor = tobj.co2Factor();
				ch4Factor = tobj.ch4Factor();
				n2oFactor = tobj.n2oFactor();
				transportData.get(i).setCo2(toString(co2Factor));
				transportData.get(i).setCh4(toString(ch4Factor));
				transportData.get(i).setN2o(toString(n2oFactor));
				transportData.get(i)
						.setCo2e(toString(tobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				transportData.get(i).setBiofuelCo2(toString(tobj.bioCo2Factor()));
				transportData.get(i).setEfCo2e(toString(tobj.efFactor(data.getDataset())));
//			System.out.println(transportData.toString());
			}
		} else {
			transportData.add(new TransportUD());
		}

		PurchasedElectricityUD purchasedData = data.getPurchasedElectricity();
		if (!purchasedData.getCalcAppr().equals("")) {
			PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
					toInt(purchasedData.getAmtElecConsumption()), purchasedData.getUnits(), purchasedData.getCalcAppr(),
					purchasedData.getTypeEF(), purchasedData.getCustomEF(), companyId);
			co2Factor = pobj.co2Factor();
			ch4Factor = pobj.ch4Factor();
			n2oFactor = pobj.n2oFactor();
			purchasedData.setCo2(toString(co2Factor));
			purchasedData.setCh4(toString(ch4Factor));
			purchasedData.setN2o(toString(n2oFactor));
			purchasedData.setCo2e(toString(pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
			purchasedData.setEfCo2e(toString(pobj.purchased_EF(data.getDataset())));
//			System.out.println(purchasedData.toString());
		} else {
			purchasedData = new PurchasedElectricityUD();
		}

		RefrigerantsUD refrigerantData = data.getRefrigerants();
		if (!refrigerantData.getRefUsed().equals("")) {
			RefrigerantsFormule robj = new RefrigerantsFormule(toFloat(refrigerantData.getRefInvtryBgnYear()),
					toFloat(refrigerantData.getRefInvtryEndYear()), toFloat(refrigerantData.getRefPurchased()),
					toFloat(refrigerantData.getRefReturnedByUsers()),
					toFloat(refrigerantData.getRefReturnedRecycling()),
					toFloat(refrigerantData.getRefChargedEquipment()), toFloat(refrigerantData.getRefDelivered()),
					toFloat(refrigerantData.getRefReturnedProducers()), toFloat(refrigerantData.getRefSentRecycling()),
					toFloat(refrigerantData.getRefSentDestruction()), refrigerantData.getRefUsed(),
					toFloat(refrigerantData.getNameplateCap()), toFloat(refrigerantData.getParticalCharge()),
					toFloat(refrigerantData.getFullCharge()), companyId);
			refrigerantData.setCo2Equivalent(String.valueOf(robj.factorCalculate()));
			refrigerantData.setRefChargedEquipmentZ(String.valueOf(robj.refCharged()));
//		System.out.println(refrigerantData.toString());
		} else {
			refrigerantData = new RefrigerantsUD();
		}

		ScopeUserData sudobj = new ScopeUserData(data.getUserId(), data.getCompanyId(), data.getParentCompanyName(),
				data.getTimestamp(), data.getNameOfCreator(), data.getYear(), data.getDataset(), facilityName,
				stationaryData, mobileData, refrigerantData, purchasedData, transportData, data.getStatus(),
				data.getMessage());

		if (ScopeUserDataRepository.findById(Id).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
			sudobj.setId(Id);
			ScopeUserDataRepository.save(sudobj);
			return ResponseEntity.status(HttpStatus.OK).build();
		}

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

	@GetMapping("/company")
	public ResponseEntity<List<Company>> getCompany() {
		try {
			List<Company> companyData = new ArrayList<Company>();

			CompanyRepository.findAll().forEach(companyData::add);

			if (companyData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(companyData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/company")
	public ResponseEntity<Company> addCompany(@RequestBody Company companyData) {
		try {
			if (companyData.getName() == null) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}
			Company newCompanyData = CompanyRepository.insert(companyData);
			Business bobj = new Business();
			bobj.setCompanyId(newCompanyData.getId());
			BusinessRepository.save(bobj);
			return new ResponseEntity<Company>(newCompanyData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/summary")
	public ResponseEntity<Map<String, Object>> getSummary(@RequestParam(required = true) String companyId) {
		Map<String, Object> value = scopeServices.summary(companyId);
		return new ResponseEntity<Map<String, Object>>(value, HttpStatus.OK);
	}

//	@GetMapping("/supersummary")
//	public ResponseEntity<List<ScopeUserData>> getSuperSummary(
//			@RequestParam(required = true) String parentCompanyName) {
////		Map<String, Object> value = scopeServices.supersummary(parentCompanyName);
//		return new ResponseEntity<List<ScopeUserData>>(
//				ScopeUserDataRepository.findByparentCompanyName(parentCompanyName), HttpStatus.OK);
//	}

	@GetMapping("/supersummary")
	public ResponseEntity<Map<String, Object>> getSuperSummary(
			@RequestParam(required = true) String parentCompanyName) {
		Map<String, Object> value = new LinkedHashMap<String, Object>();
		Map<String, Object> company = scopeServices.supersummary(parentCompanyName);
		Map<String, Object> facility = scopeServices.supersummaryFacility(parentCompanyName);
		value.put("company", company);
		value.put("facility", facility);
		return new ResponseEntity<Map<String, Object>>(value, HttpStatus.OK);
	}

	@Value("${upload.path}")
	private String uploadPath;

	@PostMapping("/upload") // excel columns change after facility update
	public ResponseEntity handleFileUpload(@RequestParam("body") String body,
			@RequestParam("file") MultipartFile file) {
		Path root = Paths.get(uploadPath);
		Map<String, Object> map = null;
		ObjectMapper mapper = new ObjectMapper();
		DataFormatter df = new DataFormatter();
		ScopeUserData data = new ScopeUserData();

		try {
			map = mapper.readValue(body, Map.class);
			XSSFWorkbook wb = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet = wb.getSheetAt(0);

			data.setUserId((String) map.get("userId"));
			data.setCompanyId((String) map.get("companyId"));
			data.setParentCompanyName((String) map.get("parentCompanyName"));
			data.setTimestamp((String) map.get("timestamp"));
			data.setNameOfCreator((String) map.get("nameOfCreator"));
			data.setStatus((String) map.get("status"));
			data.setMessage((String) map.get("message"));

//			for (Row row : sheet) {
//				String key = df.formatCellValue(row.getCell(0));
//				String value = df.formatCellValue(row.getCell(1));
//				System.out.println(key + " " + value);
//			}

			data.setYear(df.formatCellValue(sheet.getRow(0).getCell(1)));
			data.setDataset(df.formatCellValue(sheet.getRow(1).getCell(1)));
			data.setFacilityName(df.formatCellValue(sheet.getRow(2).getCell(1)));

			StationaryCombustionUD scData = new StationaryCombustionUD();
//			scData.setFacilityId(df.formatCellValue(sheet.getRow(3).getCell(1)));
			scData.setCustomEF(df.formatCellValue(sheet.getRow(4).getCell(1)));
			scData.setFuel(df.formatCellValue(sheet.getRow(5).getCell(1)));
			scData.setAmtFuel(df.formatCellValue(sheet.getRow(6).getCell(1)));
			scData.setUnits(df.formatCellValue(sheet.getRow(7).getCell(1)));
			data.setStationaryCombustion(scData);

//			System.out.println(scData);

			MobileCombustionUD mcData = new MobileCombustionUD();
//			mcData.setFacilityId(df.formatCellValue(sheet.getRow(9).getCell(1)));
			mcData.setActType(df.formatCellValue(sheet.getRow(9).getCell(1)));
			mcData.setFuelSource(df.formatCellValue(sheet.getRow(10).getCell(1)));
			mcData.setVehicleType(df.formatCellValue(sheet.getRow(11).getCell(1)));
			mcData.setActAmt(df.formatCellValue(sheet.getRow(12).getCell(1)));
			mcData.setUnit(df.formatCellValue(sheet.getRow(13).getCell(1)));
			mcData.setDescription(df.formatCellValue(sheet.getRow(14).getCell(1)));
			data.setMobileCombustion(mcData);

//			System.out.println(mcData);

			RefrigerantsUD rData = new RefrigerantsUD();
//			rData.setFacilityId(df.formatCellValue(sheet.getRow(17).getCell(1)));
			rData.setTypeACandRefEquip(df.formatCellValue(sheet.getRow(16).getCell(1)));
			rData.setRefUsed(df.formatCellValue(sheet.getRow(17).getCell(1)));
			rData.setRefInvtryBgnYear(df.formatCellValue(sheet.getRow(18).getCell(1)));
			rData.setRefInvtryEndYear(df.formatCellValue(sheet.getRow(19).getCell(1)));
			rData.setRefPurchased(df.formatCellValue(sheet.getRow(20).getCell(1)));
			rData.setRefReturnedByUsers(df.formatCellValue(sheet.getRow(21).getCell(1)));
			rData.setRefReturnedRecycling(df.formatCellValue(sheet.getRow(22).getCell(1)));
			rData.setRefChargedEquipment(df.formatCellValue(sheet.getRow(23).getCell(1)));
			rData.setRefDelivered(df.formatCellValue(sheet.getRow(24).getCell(1)));
			rData.setRefReturnedProducers(df.formatCellValue(sheet.getRow(25).getCell(1)));
			rData.setRefSentRecycling(df.formatCellValue(sheet.getRow(26).getCell(1)));
			rData.setRefSentDestruction(df.formatCellValue(sheet.getRow(27).getCell(1)));
			rData.setNameplateCap(df.formatCellValue(sheet.getRow(28).getCell(1)));
			rData.setParticalCharge(df.formatCellValue(sheet.getRow(29).getCell(1)));
			rData.setFullCharge(df.formatCellValue(sheet.getRow(30).getCell(1)));
			data.setRefrigerants(rData);

//			System.out.println(rData);

			PurchasedElectricityUD pData = new PurchasedElectricityUD();
//			pData.setFacilityId(df.formatCellValue(sheet.getRow(34).getCell(1)));
			pData.setCalcAppr(df.formatCellValue(sheet.getRow(32).getCell(1)));
			pData.setTypeEF(df.formatCellValue(sheet.getRow(33).getCell(1)));
			pData.setCustomEF(df.formatCellValue(sheet.getRow(34).getCell(1)));
			pData.setAmtElecConsumption(df.formatCellValue(sheet.getRow(35).getCell(1)));
			pData.setUnits(df.formatCellValue(sheet.getRow(36).getCell(1)));
			data.setPurchasedElectricity(pData);

//			System.out.println(pData);

			ArrayList<TransportUD> tData = new ArrayList<TransportUD>();
			tData.get(0).setCategory(df.formatCellValue(sheet.getRow(38).getCell(1)));
			tData.get(0).setEfDataset(df.formatCellValue(sheet.getRow(39).getCell(1)));
			tData.get(0).setModeTransport(df.formatCellValue(sheet.getRow(40).getCell(1)));
			tData.get(0).setActivityType(df.formatCellValue(sheet.getRow(41).getCell(1)));
			tData.get(0).setVehicleType(df.formatCellValue(sheet.getRow(42).getCell(1)));
			tData.get(0).setAmtActType(df.formatCellValue(sheet.getRow(43).getCell(1)));
			tData.get(0).setUnit(df.formatCellValue(sheet.getRow(44).getCell(1)));
			tData.get(0).setDescription(df.formatCellValue(sheet.getRow(45).getCell(1)));
			data.setTransportation(tData);

//			System.out.println(tData);

			addScopedata(data);
//			Files.copy(file.getInputStream(), root.resolve(file.getOriginalFilename()));

//			System.out.println(file.getOriginalFilename());
			return ResponseEntity.status(HttpStatus.OK).build();
		} catch (Exception e) {
			System.out.println(e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

	}
}