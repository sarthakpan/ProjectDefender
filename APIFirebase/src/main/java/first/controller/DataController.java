package first.controller;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveOperations;
import org.springframework.cloud.gcp.data.firestore.FirestoreTemplate;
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
import first.repository.BusinessRepositoryFirebase;
import first.repository.CompanyRepositoryFirebase;
import first.repository.DropdownRepositoryFirebase;
import first.repository.ScopeUserDataRepositoryFirebase;
import first.repository.UsersRepositoryFirebase;
import first.service.ScopeUserDataServices;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@CrossOrigin(origins = "http://192.168.0.104:4200/")
@RestController
@RequestMapping("/api")
public class DataController extends BaseController {
	private final ScopeUserDataServices scopeServices;

	public DataController(ScopeUserDataServices scopeServices) {
		this.scopeServices = scopeServices;
	}

//	@Autowired
//	BusinessRepository BusinessRepository;
//	@Autowired
//	UsersRepository UsersRepository;
//	@Autowired
//	ScopeUserDataRepository ScopeUserDataRepository;
//	@Autowired
//	DropdownRepository DropdownRepository;
//	@Autowired
//	CompanyRepository CompanyRepository;
	@Autowired
	private JavaMailSender emailSender;
	@Autowired
	UsersRepositoryFirebase UsersRepositoryFirebase;
	@Autowired
	ScopeUserDataRepositoryFirebase ScopeUserDataRepositoryFirebase;
	@Autowired
	BusinessRepositoryFirebase BusinessRepositoryFirebase;
	@Autowired
	DropdownRepositoryFirebase DropdownRepositoryFirebase;
	@Autowired
	CompanyRepositoryFirebase CompanyRepositoryFirebase;
	@Autowired
	FirestoreTemplate firestoreTemplate;
	@Autowired
	FirestoreReactiveOperations firestoreOperation;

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

	@GetMapping("/firebase")
	public Flux<Dropdown> getTest() {
//		Flux<Users> udata = UsersRepositoryFirebase.findByIdAndCompanyId("61cc859e70d27116bf85f4b6",
//				"61cc5d23c803cf1f592be740");
//		List<Users> list = new ArrayList<>();
//		udata.collectList().subscribe(list::addAll);
//		List<Users> list = udata.collectList().block();
//		udata.map(x -> x.getName()).subscribe(name -> System.out.print(name));
//		return ScopeUserDataRepositoryFirebase.findBycompanyId("61cc5d23c803cf1f592be740");
//		System.out.println(DropdownRepositoryFirebase.findAll().collectList().block());
		return DropdownRepositoryFirebase.findAll();
//		return EmissionFactorRepositoryFirebase.findAll();
	}

	@PostMapping("/firebase")
	public Mono<Users> getTestPost(@RequestBody Users user) {
//		System.out.println(user.getName());
//		firestore.collection("scopeUserData").add(user);

//		scopeServices.addScopeUserData(user);
//		Users data = new Users(user);
		Mono<Users> temp = UsersRepositoryFirebase.save(user);
		return temp;
	}

	@GetMapping("/business")
	public ResponseEntity<List<Business>> getAllBusiness(@RequestParam(required = false) String companyId) {
		try {
			List<Business> businessData = new ArrayList<Business>();
			if (companyId == null)
//				BusinessRepository.findAll().forEach(businessData::add);
				businessData = BusinessRepositoryFirebase.findAll().collectList().block();
			else
//				businessData.add(BusinessRepository.findByCompanyId(companyId));
				businessData = BusinessRepositoryFirebase.findByCompanyId(companyId).collectList().block();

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
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<InventoryData> iData = bData.getInventoryData();
		if (iData == null) {
			iData = new ArrayList<InventoryData>();
		}
		iData.add(reqData);
		bData.setInventoryData(iData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/business/facilityinfo/{companyId}")
	public ResponseEntity<Business> updateFacilityInfo(@PathVariable("companyId") String companyId,
			@RequestBody FacilityInformation reqData) {
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<FacilityInformation> fData = bData.getFacilityInformation();
		if (fData == null) {
			fData = new ArrayList<FacilityInformation>();
		}
		fData.add(reqData);
		bData.setFacilityInformation(fData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping("/business/customef/{companyId}")
	public ResponseEntity<Business> updateCustomeEF(@PathVariable("companyId") String companyId,
			@RequestBody CustomEmissionFactors reqData) {
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<CustomEmissionFactors> cData = bData.getCustomEmissionFactors();
		if (cData == null) {
			cData = new ArrayList<CustomEmissionFactors>();
		}
		cData.add(reqData);
		bData.setCustomEmissionFactors(cData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/inventorydata")
	public ResponseEntity<Business> deleteInventory(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<InventoryData> iData = bData.getInventoryData();

		iData.removeIf(obj -> obj.getId().equals(id));

		bData.setInventoryData(iData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/facilityinfo")
	public ResponseEntity<Business> deleteFacility(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<FacilityInformation> fData = bData.getFacilityInformation();

		fData.removeIf(obj -> obj.getId().equals(id));

		bData.setFacilityInformation(fData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/business/customef")
	public ResponseEntity<Business> deleteCustomeEF(@RequestParam(required = true) String companyId,
			@RequestParam(required = true) String id) {
//		Business bData = BusinessRepository.findByCompanyId(companyId);
		Business bData = BusinessRepositoryFirebase.findByCompanyId(companyId).blockFirst();

		List<CustomEmissionFactors> cData = bData.getCustomEmissionFactors();

		cData.removeIf(obj -> obj.getId().equals(id));

		bData.setCustomEmissionFactors(cData);
//		BusinessRepository.save(bData);
		BusinessRepositoryFirebase.save(bData).block();
		businessData.clear();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@GetMapping("/user")
	public ResponseEntity<List<Users>> getAllUser(@RequestParam(required = false) String userId,
			@RequestParam(required = false) String companyId) {
		try {
			List<Users> userData = new ArrayList<Users>();
			if (userId == null && companyId == null)
//				UsersRepository.findAll().forEach(userData::add);
				userData = UsersRepositoryFirebase.findAll().collectList().block();
			else if (userId != null && companyId == null)
//				userData.add(UsersRepository.findById(userId).get());
				userData.add(UsersRepositoryFirebase.findById(userId).block());
			else if (userId == null && companyId != null)
//				UsersRepository.findBycompanyId(companyId).forEach(userData::add);
				userData = UsersRepositoryFirebase.findBycompanyId(companyId).collectList().block();

//			else {
//				userData.add(UsersRepository.findByIdAndCompanyId(userId, companyId));
//				for (Users var : UsersRepository.findById(userId)) {
//					if ((var.getCompanyId()).equals(companyId)) {
//						userData.add(var);
//					}
//				}
//			}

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
//			Users user = UsersRepository.findByEmailIdAndPassword(emailId, password);
			Users user = UsersRepositoryFirebase.findByEmailIdAndPassword(emailId, password).block();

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
//			if (UsersRepository.existsByemailId(user.getEmailId()))
			if (UsersRepositoryFirebase.existsByemailId(user.getEmailId()).block() != null)
				return ResponseEntity.status(HttpStatus.CONFLICT).body("emailid");
//			usersServices.addUser(user);
			UsersRepositoryFirebase.save(user).block();
			return new ResponseEntity<Object>(user, HttpStatus.CREATED);
		}
		return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT).build();
	}

	@PutMapping("/userupdate")
	public ResponseEntity<Object> updateUser(@RequestBody Map<String, String> reqData) {
//		List<Users> udata = UsersRepository.findByemailId(reqData.get("emailId"));
		List<Users> udata = UsersRepositoryFirebase.findByemailId(reqData.get("emailId")).collectList().block();
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			u.setName(reqData.get("name"));
			u.setPhoneNumber(reqData.get("phno"));
//			UsersRepository.save(u);
			UsersRepositoryFirebase.save(u).block();
			return new ResponseEntity<>(u, HttpStatus.OK);
		}
	}

	@GetMapping("/validateemail")
	public ResponseEntity checkEmail(@RequestParam(required = true) String emailId) {
//		boolean udata = UsersRepository.existsByemailId(emailId);
		Mono udata = UsersRepositoryFirebase.existsByemailId(emailId);
//		if (!udata) {
		if (udata.block() == null) {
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
//		List<Users> udata = UsersRepository.findByemailId(emailId);
		List<Users> udata = UsersRepositoryFirebase.findByemailId(emailId).collectList().block();
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			u.setPassword(password);
//			UsersRepository.save(u);
			UsersRepositoryFirebase.save(u).block();
			return new ResponseEntity<>(u, HttpStatus.OK);
		}
	}

	@PutMapping("/changepassword")
	public ResponseEntity getresetpassword(@RequestParam(required = true) String emailId,
			@RequestBody Map<String, String> passData) {
//		List<Users> udata = UsersRepository.findByemailId(emailId);
		List<Users> udata = UsersRepositoryFirebase.findByemailId(emailId).collectList().block();
		if (udata.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			Users u = udata.get(0);
			if (u.getPassword().equals(passData.get("oldpassword"))) {
				u.setPassword(passData.get("newpassword"));
//				UsersRepository.save(u);
				UsersRepositoryFirebase.save(u).block();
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
//		Optional<ScopeUserData> sdata = ScopeUserDataRepository.findById(Id);
		ScopeUserData sdata = ScopeUserDataRepositoryFirebase.findById(Id).block();
		if (sdata == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
//			ScopeUserData s = sdata.get();
			ScopeUserData s = sdata;
			s.setStatus((String) reqData.get("status"));
			s.setMessage((String) reqData.get("message"));
//			ScopeUserDataRepository.save(s);
			ScopeUserDataRepositoryFirebase.save(s).block();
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
//				ScopeUserDataRepository.findAll().forEach(sudData::add);
				sudData = ScopeUserDataRepositoryFirebase.findAll().collectList().block();
			else if (userId != null && CompanyId == null)
//				ScopeUserDataRepository.findByuserId(userId).forEach(sudData::add);
				sudData = ScopeUserDataRepositoryFirebase.findByuserId(userId).collectList().block();
			else if (userId == null && CompanyId != null)
//				ScopeUserDataRepository.findBycompanyId(CompanyId).forEach(sudData::add);
				sudData = ScopeUserDataRepositoryFirebase.findBycompanyId(CompanyId).collectList().block();
			else {
//				for (ScopeUserData var : ScopeUserDataRepository.findByuserId(userId)) {
				for (ScopeUserData var : ScopeUserDataRepositoryFirebase.findByuserId(userId).collectList().block()) {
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
		double co2Factor, ch4Factor, n2oFactor, Co2eSc = 0, Co2eMc = 0, Co2eR = 0, Co2ePe = 0;
		int flag;
		String companyId = data.getCompanyId();
		String facilityName = data.getFacilityName();

		List<MobileCombustionUD> mobileData = data.getMobileCombustion();
//		System.out.println(mobileData.toString());
		flag = 1;
		for (int i = 0; i < mobileData.size(); i++) {
			if (mobileData.get(i).getActType() != null && !mobileData.get(i).getActType().equals("")) {
				flag = 0;
				MobileCombustionFormule mobj = new MobileCombustionFormule(mobileData.get(i).getActType(),
						mobileData.get(i).getFuelSource(), mobileData.get(i).getVehicleType(),
						toInt(mobileData.get(i).getActAmt()), mobileData.get(i).getUnit(), companyId);
				co2Factor = mobj.co2Factor();
				ch4Factor = mobj.ch4Factor();
				n2oFactor = mobj.n2oFactor();
				mobileData.get(i).setCo2(toString(co2Factor));
				mobileData.get(i).setCh4(toString(ch4Factor));
				mobileData.get(i).setN2o(toString(n2oFactor));
				mobileData.get(i).setBiofuelCo2(toString(mobj.bioCo2Factor()));
				mobileData.get(i)
						.setCo2e(toString(mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				mobileData.get(i).setEfCo2e(toString(mobj.efFactor(data.getDataset())));
			}
		}
		if (flag == 1)
			mobileData.set(0, new MobileCombustionUD());

		List<StationaryCombustionUD> stationaryData = data.getStationaryCombustion();
//		System.out.println(stationaryData.toString());
		flag = 1;
		for (int i = 0; i < stationaryData.size(); i++) {
			if (stationaryData.get(i).getFuel() != null && !stationaryData.get(i).getFuel().equals("")) {
				flag = 0;
				StationaryCombustionFormule sobj = new StationaryCombustionFormule(stationaryData.get(i).getCustomEF(),
						stationaryData.get(i).getFuel(), toInt(stationaryData.get(i).getAmtFuel()),
						stationaryData.get(i).getUnits(), companyId);
				co2Factor = sobj.co2Factor();
				ch4Factor = sobj.ch4Factor();
				n2oFactor = sobj.n2oFactor();
				stationaryData.get(i).setCo2(toString(co2Factor));
				stationaryData.get(i).setCh4(toString(ch4Factor));
				stationaryData.get(i).setN2o(toString(n2oFactor));
				stationaryData.get(i)
						.setCo2e(toString(sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				stationaryData.get(i).setBiofuelCo2(toString(sobj.bioCo2Factor()));
				stationaryData.get(i).setEfCo2e(toString(sobj.efFactor(data.getDataset())));
			}
		}
		if (flag == 1)
			stationaryData.set(0, new StationaryCombustionUD());

		List<TransportUD> transportData = data.getTransportation();
//		System.out.println(transportData.toString());
		flag = 1;
		for (int i = 0; i < transportData.size(); i++) {
			if (transportData.get(i).getCategory() != null && !transportData.get(i).getCategory().equals("")) {
				flag = 0;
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
				} else if (transportData.get(i).getCategory().equals("Business Travel")
						|| transportData.get(i).getCategory().equals("Employee Commute")
						|| transportData.get(i).getCategory().equals("Upstream T&D")
						|| transportData.get(i).getCategory().equals("Downstream Transportation and Distribution")
						|| transportData.get(i).getCategory().equals("Purchased Goods and Services")
						|| transportData.get(i).getCategory().equals("Capital Goods")) {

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
				} else if (transportData.get(i).getCategory().equals("Upstream Leased Assets")
						|| transportData.get(i).getCategory().equals("Downstream Leased Assets")) {
					if (transportData.get(i).getOptions2() != null
							&& transportData.get(i).getOptions2().equals("true")) {
						if (transportData.get(i).getFuelSc() != null && !transportData.get(i).getFuelSc().equals("")) {
							StationaryCombustionFormule sobj = new StationaryCombustionFormule(
									transportData.get(i).getCustomEFSc(), transportData.get(i).getFuelSc(),
									toInt(transportData.get(i).getAmtFuelSc()), transportData.get(i).getUnitsSc(),
									companyId);
							co2Factor = sobj.co2Factor();
							ch4Factor = sobj.ch4Factor();
							n2oFactor = sobj.n2oFactor();
							Co2eSc = sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getActTypeMc() != null
								&& !transportData.get(i).getActTypeMc().equals("")) {
							MobileCombustionFormule mobj = new MobileCombustionFormule(
									transportData.get(i).getActTypeMc(), transportData.get(i).getFuelSourceMc(),
									transportData.get(i).getVehicleTypeMc(), toInt(transportData.get(i).getActAmtMc()),
									transportData.get(i).getUnitMc(), companyId);
							co2Factor = mobj.co2Factor();
							ch4Factor = mobj.ch4Factor();
							n2oFactor = mobj.n2oFactor();
							Co2eMc = mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getRefUsedR() != null
								&& !transportData.get(i).getRefUsedR().equals("")) {
							RefrigerantsFormule robj = new RefrigerantsFormule(
									toFloat(transportData.get(i).getRefInvtryBgnYearR()),
									toFloat(transportData.get(i).getRefInvtryEndYearR()),
									toFloat(transportData.get(i).getRefPurchasedR()),
									toFloat(transportData.get(i).getRefReturnedByUsersR()),
									toFloat(transportData.get(i).getRefReturnedRecyclingR()),
									toFloat(transportData.get(i).getRefChargedEquipmentR()),
									toFloat(transportData.get(i).getRefDeliveredR()),
									toFloat(transportData.get(i).getRefReturnedProducersR()),
									toFloat(transportData.get(i).getRefSentRecyclingR()),
									toFloat(transportData.get(i).getRefSentDestructionR()),
									transportData.get(i).getRefUsedR(),
									toFloat(transportData.get(i).getNameplateCapR()),
									toFloat(transportData.get(i).getParticalChargeR()),
									toFloat(transportData.get(i).getFullChargeR()), companyId);
							Co2eR = robj.factorCalculate();
						}

						if (transportData.get(i).getCalcApprPe() != null
								&& !transportData.get(i).getCalcApprPe().equals("")) {
							PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
									toInt(transportData.get(i).getAmtElecConsumptionPe()),
									transportData.get(i).getUnitsPe(), transportData.get(i).getCalcApprPe(),
									transportData.get(i).getTypeEFPe(), transportData.get(i).getCustomEFPe(),
									companyId);
							co2Factor = pobj.co2Factor();
							ch4Factor = pobj.ch4Factor();
							n2oFactor = pobj.n2oFactor();
							Co2ePe = pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						transportData.get(i).setCo2e(toString(Co2eSc + Co2eMc + Co2eR + Co2ePe));
					} else if (transportData.get(i).getOptions3() != null
							&& transportData.get(i).getOptions3().equals("true")) {
						transportData.get(i).setCo2e(toString(toFloat(transportData.get(i).getLessorS1Co2())
								+ toFloat(transportData.get(i).getLessorS2Co2())));
					} else if ((transportData.get(i).getOptions1().equals("false")
							&& transportData.get(i).getOptions1() != null)
							|| (transportData.get(i).getOptions3().equals("false")
									&& transportData.get(i).getOptions3() != null)) {
						transportData.get(i)
								.setCo2e(toString(toFloat(transportData.get(i).getLeasedSpace()) / 1000
										* (toFloat(transportData.get(i).getLeasedSpaceCo2())
												+ toFloat(transportData.get(i).getLeasedSpaceNh4())
												+ toFloat(transportData.get(i).getLeasedSpaceN2o()))));
					}
				} else if (transportData.get(i).getCategory().equals("Franchises")) {
					if (transportData.get(i).getOptions1F() != null
							&& transportData.get(i).getOptions1F().equals("true")) {
						if (transportData.get(i).getFuelSc() != null && !transportData.get(i).getFuelSc().equals("")) {
							StationaryCombustionFormule sobj = new StationaryCombustionFormule(
									transportData.get(i).getCustomEFSc(), transportData.get(i).getFuelSc(),
									toInt(transportData.get(i).getAmtFuelSc()), transportData.get(i).getUnitsSc(),
									companyId);
							co2Factor = sobj.co2Factor();
							ch4Factor = sobj.ch4Factor();
							n2oFactor = sobj.n2oFactor();
							Co2eSc = sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getActTypeMc() != null
								&& !transportData.get(i).getActTypeMc().equals("")) {
							MobileCombustionFormule mobj = new MobileCombustionFormule(
									transportData.get(i).getActTypeMc(), transportData.get(i).getFuelSourceMc(),
									transportData.get(i).getVehicleTypeMc(), toInt(transportData.get(i).getActAmtMc()),
									transportData.get(i).getUnitMc(), companyId);
							co2Factor = mobj.co2Factor();
							ch4Factor = mobj.ch4Factor();
							n2oFactor = mobj.n2oFactor();
							Co2eMc = mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getRefUsedR() != null
								&& !transportData.get(i).getRefUsedR().equals("")) {
							RefrigerantsFormule robj = new RefrigerantsFormule(
									toFloat(transportData.get(i).getRefInvtryBgnYearR()),
									toFloat(transportData.get(i).getRefInvtryEndYearR()),
									toFloat(transportData.get(i).getRefPurchasedR()),
									toFloat(transportData.get(i).getRefReturnedByUsersR()),
									toFloat(transportData.get(i).getRefReturnedRecyclingR()),
									toFloat(transportData.get(i).getRefChargedEquipmentR()),
									toFloat(transportData.get(i).getRefDeliveredR()),
									toFloat(transportData.get(i).getRefReturnedProducersR()),
									toFloat(transportData.get(i).getRefSentRecyclingR()),
									toFloat(transportData.get(i).getRefSentDestructionR()),
									transportData.get(i).getRefUsedR(),
									toFloat(transportData.get(i).getNameplateCapR()),
									toFloat(transportData.get(i).getParticalChargeR()),
									toFloat(transportData.get(i).getFullChargeR()), companyId);
							Co2eR = robj.factorCalculate();
						}

						if (transportData.get(i).getCalcApprPe() != null
								&& !transportData.get(i).getCalcApprPe().equals("")) {
							PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
									toInt(transportData.get(i).getAmtElecConsumptionPe()),
									transportData.get(i).getUnitsPe(), transportData.get(i).getCalcApprPe(),
									transportData.get(i).getTypeEFPe(), transportData.get(i).getCustomEFPe(),
									companyId);
							co2Factor = pobj.co2Factor();
							ch4Factor = pobj.ch4Factor();
							n2oFactor = pobj.n2oFactor();
							Co2ePe = pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						transportData.get(i).setCo2e(toString(Co2eSc + Co2eMc + Co2eR + Co2ePe));
					} else if (transportData.get(i).getOptions2F() != null
							&& transportData.get(i).getOptions2F().equals("true")) {
						transportData.get(i)
								.setCo2e(toString((toFloat(transportData.get(i).getFranchiseeS1Co2())
										* toFloat(transportData.get(i).getFranchiseeS1Co2Percentage()) / 100)
										+ (toFloat(transportData.get(i).getFranchiseeS2Co2())
												* toFloat(transportData.get(i).getFranchiseeS2Co2Percentage()) / 100)
										+ (toFloat(transportData.get(i).getFranchiseeS3Co2())
												* toFloat(transportData.get(i).getFranchiseeS3Co2Percentage()) / 100)));
					} else if ((transportData.get(i).getOptions2F().equals("false")
							&& transportData.get(i).getOptions2F() != null)) {
						transportData.get(i)
								.setCo2e(toString(toFloat(transportData.get(i).getFranchisorSpace())
										/ toFloat(transportData.get(i).getFranchiseeSpace()) / 1000
										* (toFloat(transportData.get(i).getFranchiseeCo2())
												+ toFloat(transportData.get(i).getFranchiseeNh4())
												+ toFloat(transportData.get(i).getFranchiseeN2o()))));
					}
				}
			}
		}
		if (flag == 1)
			transportData.set(0, new TransportUD());

		List<PurchasedElectricityUD> purchasedData = data.getPurchasedElectricity();
//		System.out.println(purchasedData.toString());
		flag = 1;
		for (int i = 0; i < purchasedData.size(); i++) {
			if (purchasedData.get(i).getCalcAppr() != null && !purchasedData.get(i).getCalcAppr().equals("")) {
				flag = 0;
				PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
						toInt(purchasedData.get(i).getAmtElecConsumption()), purchasedData.get(i).getUnits(),
						purchasedData.get(i).getCalcAppr(), purchasedData.get(i).getTypeEF(),
						purchasedData.get(i).getCustomEF(), companyId);
				co2Factor = pobj.co2Factor();
				ch4Factor = pobj.ch4Factor();
				n2oFactor = pobj.n2oFactor();
				purchasedData.get(i).setCo2(toString(co2Factor));
				purchasedData.get(i).setCh4(toString(ch4Factor));
				purchasedData.get(i).setN2o(toString(n2oFactor));
				purchasedData.get(i)
						.setCo2e(toString(pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				purchasedData.get(i).setEfCo2e(toString(pobj.purchased_EF(data.getDataset())));
			}
		}
		if (flag == 1)
			purchasedData.set(0, new PurchasedElectricityUD());

		List<RefrigerantsUD> refrigerantData = data.getRefrigerants();
//		System.out.println(refrigerantData.toString());
		flag = 1;
		for (int i = 0; i < refrigerantData.size(); i++) {
			if (refrigerantData.get(i).getRefUsed() != null && !refrigerantData.get(i).getRefUsed().equals("")) {
				flag = 0;
				RefrigerantsFormule robj = new RefrigerantsFormule(
						toFloat(refrigerantData.get(i).getRefInvtryBgnYear()),
						toFloat(refrigerantData.get(i).getRefInvtryEndYear()),
						toFloat(refrigerantData.get(i).getRefPurchased()),
						toFloat(refrigerantData.get(i).getRefReturnedByUsers()),
						toFloat(refrigerantData.get(i).getRefReturnedRecycling()),
						toFloat(refrigerantData.get(i).getRefChargedEquipment()),
						toFloat(refrigerantData.get(i).getRefDelivered()),
						toFloat(refrigerantData.get(i).getRefReturnedProducers()),
						toFloat(refrigerantData.get(i).getRefSentRecycling()),
						toFloat(refrigerantData.get(i).getRefSentDestruction()), refrigerantData.get(i).getRefUsed(),
						toFloat(refrigerantData.get(i).getNameplateCap()),
						toFloat(refrigerantData.get(i).getParticalCharge()),
						toFloat(refrigerantData.get(i).getFullCharge()), companyId);
				refrigerantData.get(i).setCo2Equivalent(String.valueOf(robj.factorCalculate()));
				refrigerantData.get(i).setRefChargedEquipmentZ(String.valueOf(robj.refCharged()));
			}
		}
		if (flag == 1)
			refrigerantData.set(0, new RefrigerantsUD());

		ScopeUserData sudobj = new ScopeUserData(data.getUserId(), data.getCompanyId(), data.getParentCompanyName(),
				data.getTimestamp(), data.getNameOfCreator(), data.getYear(), data.getDataset(), facilityName,
				stationaryData, mobileData, refrigerantData, purchasedData, transportData, data.getStatus(),
				data.getMessage());
//		scopeServices.addScopeUserData(sudobj);
		ScopeUserDataRepositoryFirebase.save(sudobj).block();

		return ResponseEntity.status(HttpStatus.CREATED).build();

	}

	@PutMapping("/scopeuserdataupdate")
	public ResponseEntity<ScopeUserData> updateScopedata(@RequestParam(required = true) String Id,
			@RequestBody ScopeUserData data) throws Exception {
		double co2Factor, ch4Factor, n2oFactor, Co2eSc = 0, Co2eMc = 0, Co2eR = 0, Co2ePe = 0;
		int flag;
		String companyId = data.getCompanyId();
		String facilityName = data.getFacilityName();

		List<MobileCombustionUD> mobileData = data.getMobileCombustion();
//		System.out.println(mobileData.toString());
		flag = 1;
		for (int i = 0; i < mobileData.size(); i++) {
			if (mobileData.get(i).getActType() != null && !mobileData.get(i).getActType().equals("")) {
				flag = 0;
				MobileCombustionFormule mobj = new MobileCombustionFormule(mobileData.get(i).getActType(),
						mobileData.get(i).getFuelSource(), mobileData.get(i).getVehicleType(),
						toInt(mobileData.get(i).getActAmt()), mobileData.get(i).getUnit(), companyId);
				co2Factor = mobj.co2Factor();
				ch4Factor = mobj.ch4Factor();
				n2oFactor = mobj.n2oFactor();
				mobileData.get(i).setCo2(toString(co2Factor));
				mobileData.get(i).setCh4(toString(ch4Factor));
				mobileData.get(i).setN2o(toString(n2oFactor));
				mobileData.get(i).setBiofuelCo2(toString(mobj.bioCo2Factor()));
				mobileData.get(i)
						.setCo2e(toString(mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				mobileData.get(i).setEfCo2e(toString(mobj.efFactor(data.getDataset())));
			}
		}
		if (flag == 1)
			mobileData.set(0, new MobileCombustionUD());

		List<StationaryCombustionUD> stationaryData = data.getStationaryCombustion();
//		System.out.println(stationaryData.toString());
		flag = 1;
		for (int i = 0; i < stationaryData.size(); i++) {
			if (stationaryData.get(i).getFuel() != null && !stationaryData.get(i).getFuel().equals("")) {
				flag = 0;
				StationaryCombustionFormule sobj = new StationaryCombustionFormule(stationaryData.get(i).getCustomEF(),
						stationaryData.get(i).getFuel(), toInt(stationaryData.get(i).getAmtFuel()),
						stationaryData.get(i).getUnits(), companyId);
				co2Factor = sobj.co2Factor();
				ch4Factor = sobj.ch4Factor();
				n2oFactor = sobj.n2oFactor();
				stationaryData.get(i).setCo2(toString(co2Factor));
				stationaryData.get(i).setCh4(toString(ch4Factor));
				stationaryData.get(i).setN2o(toString(n2oFactor));
				stationaryData.get(i)
						.setCo2e(toString(sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				stationaryData.get(i).setBiofuelCo2(toString(sobj.bioCo2Factor()));
				stationaryData.get(i).setEfCo2e(toString(sobj.efFactor(data.getDataset())));
			}
		}
		if (flag == 1)
			stationaryData.set(0, new StationaryCombustionUD());

		List<TransportUD> transportData = data.getTransportation();
//		System.out.println(transportData.toString());
		flag = 1;
		for (int i = 0; i < transportData.size(); i++) {
			if (transportData.get(i).getCategory() != null && !transportData.get(i).getCategory().equals("")) {
				flag = 0;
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
				} else if (transportData.get(i).getCategory().equals("Business Travel")
						|| transportData.get(i).getCategory().equals("Employee Commute")
						|| transportData.get(i).getCategory().equals("Upstream T&D")
						|| transportData.get(i).getCategory().equals("Downstream Transportation and Distribution")
						|| transportData.get(i).getCategory().equals("Purchased Goods and Services")
						|| transportData.get(i).getCategory().equals("Capital Goods")) {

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
				} else if (transportData.get(i).getCategory().equals("Upstream Leased Assets")
						|| transportData.get(i).getCategory().equals("Downstream Leased Assets")) {
					if (transportData.get(i).getOptions2() != null
							&& transportData.get(i).getOptions2().equals("true")) {
						if (transportData.get(i).getFuelSc() != null && !transportData.get(i).getFuelSc().equals("")) {
							StationaryCombustionFormule sobj = new StationaryCombustionFormule(
									transportData.get(i).getCustomEFSc(), transportData.get(i).getFuelSc(),
									toInt(transportData.get(i).getAmtFuelSc()), transportData.get(i).getUnitsSc(),
									companyId);
							co2Factor = sobj.co2Factor();
							ch4Factor = sobj.ch4Factor();
							n2oFactor = sobj.n2oFactor();
							Co2eSc = sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getActTypeMc() != null
								&& !transportData.get(i).getActTypeMc().equals("")) {
							MobileCombustionFormule mobj = new MobileCombustionFormule(
									transportData.get(i).getActTypeMc(), transportData.get(i).getFuelSourceMc(),
									transportData.get(i).getVehicleTypeMc(), toInt(transportData.get(i).getActAmtMc()),
									transportData.get(i).getUnitMc(), companyId);
							co2Factor = mobj.co2Factor();
							ch4Factor = mobj.ch4Factor();
							n2oFactor = mobj.n2oFactor();
							Co2eMc = mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getRefUsedR() != null
								&& !transportData.get(i).getRefUsedR().equals("")) {
							RefrigerantsFormule robj = new RefrigerantsFormule(
									toFloat(transportData.get(i).getRefInvtryBgnYearR()),
									toFloat(transportData.get(i).getRefInvtryEndYearR()),
									toFloat(transportData.get(i).getRefPurchasedR()),
									toFloat(transportData.get(i).getRefReturnedByUsersR()),
									toFloat(transportData.get(i).getRefReturnedRecyclingR()),
									toFloat(transportData.get(i).getRefChargedEquipmentR()),
									toFloat(transportData.get(i).getRefDeliveredR()),
									toFloat(transportData.get(i).getRefReturnedProducersR()),
									toFloat(transportData.get(i).getRefSentRecyclingR()),
									toFloat(transportData.get(i).getRefSentDestructionR()),
									transportData.get(i).getRefUsedR(),
									toFloat(transportData.get(i).getNameplateCapR()),
									toFloat(transportData.get(i).getParticalChargeR()),
									toFloat(transportData.get(i).getFullChargeR()), companyId);
							Co2eR = robj.factorCalculate();
						}

						if (transportData.get(i).getCalcApprPe() != null
								&& !transportData.get(i).getCalcApprPe().equals("")) {
							PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
									toInt(transportData.get(i).getAmtElecConsumptionPe()),
									transportData.get(i).getUnitsPe(), transportData.get(i).getCalcApprPe(),
									transportData.get(i).getTypeEFPe(), transportData.get(i).getCustomEFPe(),
									companyId);
							co2Factor = pobj.co2Factor();
							ch4Factor = pobj.ch4Factor();
							n2oFactor = pobj.n2oFactor();
							Co2ePe = pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						transportData.get(i).setCo2e(toString(Co2eSc + Co2eMc + Co2eR + Co2ePe));
					} else if (transportData.get(i).getOptions3() != null
							&& transportData.get(i).getOptions3().equals("true")) {
						transportData.get(i).setCo2e(toString(toFloat(transportData.get(i).getLessorS1Co2())
								+ toFloat(transportData.get(i).getLessorS2Co2())));
					} else if ((transportData.get(i).getOptions1().equals("false")
							&& transportData.get(i).getOptions1() != null)
							|| (transportData.get(i).getOptions3().equals("false")
									&& transportData.get(i).getOptions3() != null)) {
						transportData.get(i)
								.setCo2e(toString(toFloat(transportData.get(i).getLeasedSpace()) / 1000
										* (toFloat(transportData.get(i).getLeasedSpaceCo2())
												+ toFloat(transportData.get(i).getLeasedSpaceNh4())
												+ toFloat(transportData.get(i).getLeasedSpaceN2o()))));
					}
				} else if (transportData.get(i).getCategory().equals("Franchises")) {
					if (transportData.get(i).getOptions1F() != null
							&& transportData.get(i).getOptions1F().equals("true")) {
						if (transportData.get(i).getFuelSc() != null && !transportData.get(i).getFuelSc().equals("")) {
							StationaryCombustionFormule sobj = new StationaryCombustionFormule(
									transportData.get(i).getCustomEFSc(), transportData.get(i).getFuelSc(),
									toInt(transportData.get(i).getAmtFuelSc()), transportData.get(i).getUnitsSc(),
									companyId);
							co2Factor = sobj.co2Factor();
							ch4Factor = sobj.ch4Factor();
							n2oFactor = sobj.n2oFactor();
							Co2eSc = sobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getActTypeMc() != null
								&& !transportData.get(i).getActTypeMc().equals("")) {
							MobileCombustionFormule mobj = new MobileCombustionFormule(
									transportData.get(i).getActTypeMc(), transportData.get(i).getFuelSourceMc(),
									transportData.get(i).getVehicleTypeMc(), toInt(transportData.get(i).getActAmtMc()),
									transportData.get(i).getUnitMc(), companyId);
							co2Factor = mobj.co2Factor();
							ch4Factor = mobj.ch4Factor();
							n2oFactor = mobj.n2oFactor();
							Co2eMc = mobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						if (transportData.get(i).getRefUsedR() != null
								&& !transportData.get(i).getRefUsedR().equals("")) {
							RefrigerantsFormule robj = new RefrigerantsFormule(
									toFloat(transportData.get(i).getRefInvtryBgnYearR()),
									toFloat(transportData.get(i).getRefInvtryEndYearR()),
									toFloat(transportData.get(i).getRefPurchasedR()),
									toFloat(transportData.get(i).getRefReturnedByUsersR()),
									toFloat(transportData.get(i).getRefReturnedRecyclingR()),
									toFloat(transportData.get(i).getRefChargedEquipmentR()),
									toFloat(transportData.get(i).getRefDeliveredR()),
									toFloat(transportData.get(i).getRefReturnedProducersR()),
									toFloat(transportData.get(i).getRefSentRecyclingR()),
									toFloat(transportData.get(i).getRefSentDestructionR()),
									transportData.get(i).getRefUsedR(),
									toFloat(transportData.get(i).getNameplateCapR()),
									toFloat(transportData.get(i).getParticalChargeR()),
									toFloat(transportData.get(i).getFullChargeR()), companyId);
							Co2eR = robj.factorCalculate();
						}

						if (transportData.get(i).getCalcApprPe() != null
								&& !transportData.get(i).getCalcApprPe().equals("")) {
							PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
									toInt(transportData.get(i).getAmtElecConsumptionPe()),
									transportData.get(i).getUnitsPe(), transportData.get(i).getCalcApprPe(),
									transportData.get(i).getTypeEFPe(), transportData.get(i).getCustomEFPe(),
									companyId);
							co2Factor = pobj.co2Factor();
							ch4Factor = pobj.ch4Factor();
							n2oFactor = pobj.n2oFactor();
							Co2ePe = pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor);
						}

						transportData.get(i).setCo2e(toString(Co2eSc + Co2eMc + Co2eR + Co2ePe));
					} else if (transportData.get(i).getOptions2F() != null
							&& transportData.get(i).getOptions2F().equals("true")) {
						transportData.get(i)
								.setCo2e(toString((toFloat(transportData.get(i).getFranchiseeS1Co2())
										* toFloat(transportData.get(i).getFranchiseeS1Co2Percentage()) / 100)
										+ (toFloat(transportData.get(i).getFranchiseeS2Co2())
												* toFloat(transportData.get(i).getFranchiseeS2Co2Percentage()) / 100)
										+ (toFloat(transportData.get(i).getFranchiseeS3Co2())
												* toFloat(transportData.get(i).getFranchiseeS3Co2Percentage()) / 100)));
					} else if ((transportData.get(i).getOptions2F().equals("false")
							&& transportData.get(i).getOptions2F() != null)) {
						transportData.get(i)
								.setCo2e(toString(toFloat(transportData.get(i).getFranchisorSpace())
										/ toFloat(transportData.get(i).getFranchiseeSpace()) / 1000
										* (toFloat(transportData.get(i).getFranchiseeCo2())
												+ toFloat(transportData.get(i).getFranchiseeNh4())
												+ toFloat(transportData.get(i).getFranchiseeN2o()))));
					}
				}
			}
		}
		if (flag == 1)
			transportData.set(0, new TransportUD());

		List<PurchasedElectricityUD> purchasedData = data.getPurchasedElectricity();
//		System.out.println(purchasedData.toString());
		flag = 1;
		for (int i = 0; i < purchasedData.size(); i++) {
			if (purchasedData.get(i).getCalcAppr() != null && !purchasedData.get(i).getCalcAppr().equals("")) {
				flag = 0;
				PurchasedFormule pobj = new PurchasedFormule(toInt(facilityName),
						toInt(purchasedData.get(i).getAmtElecConsumption()), purchasedData.get(i).getUnits(),
						purchasedData.get(i).getCalcAppr(), purchasedData.get(i).getTypeEF(),
						purchasedData.get(i).getCustomEF(), companyId);
				co2Factor = pobj.co2Factor();
				ch4Factor = pobj.ch4Factor();
				n2oFactor = pobj.n2oFactor();
				purchasedData.get(i).setCo2(toString(co2Factor));
				purchasedData.get(i).setCh4(toString(ch4Factor));
				purchasedData.get(i).setN2o(toString(n2oFactor));
				purchasedData.get(i)
						.setCo2e(toString(pobj.Co2eFactor(data.getDataset(), co2Factor, ch4Factor, n2oFactor)));
				purchasedData.get(i).setEfCo2e(toString(pobj.purchased_EF(data.getDataset())));
			}
		}
		if (flag == 1)
			purchasedData.set(0, new PurchasedElectricityUD());

		List<RefrigerantsUD> refrigerantData = data.getRefrigerants();
//		System.out.println(refrigerantData.toString());
		flag = 1;
		for (int i = 0; i < refrigerantData.size(); i++) {
			if (refrigerantData.get(i).getRefUsed() != null && !refrigerantData.get(i).getRefUsed().equals("")) {
				flag = 0;
				RefrigerantsFormule robj = new RefrigerantsFormule(
						toFloat(refrigerantData.get(i).getRefInvtryBgnYear()),
						toFloat(refrigerantData.get(i).getRefInvtryEndYear()),
						toFloat(refrigerantData.get(i).getRefPurchased()),
						toFloat(refrigerantData.get(i).getRefReturnedByUsers()),
						toFloat(refrigerantData.get(i).getRefReturnedRecycling()),
						toFloat(refrigerantData.get(i).getRefChargedEquipment()),
						toFloat(refrigerantData.get(i).getRefDelivered()),
						toFloat(refrigerantData.get(i).getRefReturnedProducers()),
						toFloat(refrigerantData.get(i).getRefSentRecycling()),
						toFloat(refrigerantData.get(i).getRefSentDestruction()), refrigerantData.get(i).getRefUsed(),
						toFloat(refrigerantData.get(i).getNameplateCap()),
						toFloat(refrigerantData.get(i).getParticalCharge()),
						toFloat(refrigerantData.get(i).getFullCharge()), companyId);
				refrigerantData.get(i).setCo2Equivalent(String.valueOf(robj.factorCalculate()));
				refrigerantData.get(i).setRefChargedEquipmentZ(String.valueOf(robj.refCharged()));
			}
		}
		if (flag == 1)
			refrigerantData.set(0, new RefrigerantsUD());

		ScopeUserData sudobj = new ScopeUserData(data.getUserId(), data.getCompanyId(), data.getParentCompanyName(),
				data.getTimestamp(), data.getNameOfCreator(), data.getYear(), data.getDataset(), facilityName,
				stationaryData, mobileData, refrigerantData, purchasedData, transportData, data.getStatus(),
				data.getMessage());

//		if (ScopeUserDataRepository.findById(Id).isEmpty()) {
		if (ScopeUserDataRepositoryFirebase.existsById(Id).block() == false) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
			sudobj.setId(Id);
//			ScopeUserDataRepository.save(sudobj);
			ScopeUserDataRepositoryFirebase.save(sudobj).block();
			return ResponseEntity.status(HttpStatus.OK).build();
		}

	}

	@GetMapping("/dropdown")
	public ResponseEntity<List<Dropdown>> getAllDropdown() {
		try {
			List<Dropdown> dropdownData = new ArrayList<Dropdown>();

//			DropdownRepository.findAll().forEach(dropdownData::add);
			dropdownData = DropdownRepositoryFirebase.findAll().collectList().block();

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

//			CompanyRepository.findAll().forEach(companyData::add);
			companyData = CompanyRepositoryFirebase.findAll().collectList().block();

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
//			Company newCompanyData = CompanyRepository.insert(companyData);
			Company newCompanyData = CompanyRepositoryFirebase.save(companyData).block();
			Business bobj = new Business();
			bobj.setCompanyId(newCompanyData.getId());
//			BusinessRepository.save(bobj);
			BusinessRepositoryFirebase.save(bobj).block();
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

			ArrayList<StationaryCombustionUD> scData = new ArrayList<StationaryCombustionUD>();
//			scData.setFacilityId(df.formatCellValue(sheet.getRow(3).getCell(1)));
			if (df.formatCellValue(sheet.getRow(4).getCell(1)).equals("true"))
				scData.get(0).setCustomEF(true);
			else
				scData.get(0).setCustomEF(false);
			scData.get(0).setFuel(df.formatCellValue(sheet.getRow(5).getCell(1)));
			scData.get(0).setAmtFuel(df.formatCellValue(sheet.getRow(6).getCell(1)));
			scData.get(0).setUnits(df.formatCellValue(sheet.getRow(7).getCell(1)));
			data.setStationaryCombustion(scData);

//			System.out.println(scData);

			ArrayList<MobileCombustionUD> mcData = new ArrayList<MobileCombustionUD>();
//			mcData.setFacilityId(df.formatCellValue(sheet.getRow(9).getCell(1)));
			mcData.get(0).setActType(df.formatCellValue(sheet.getRow(9).getCell(1)));
			mcData.get(0).setFuelSource(df.formatCellValue(sheet.getRow(10).getCell(1)));
			mcData.get(0).setVehicleType(df.formatCellValue(sheet.getRow(11).getCell(1)));
			mcData.get(0).setActAmt(df.formatCellValue(sheet.getRow(12).getCell(1)));
			mcData.get(0).setUnit(df.formatCellValue(sheet.getRow(13).getCell(1)));
			mcData.get(0).setDescription(df.formatCellValue(sheet.getRow(14).getCell(1)));
			data.setMobileCombustion(mcData);

//			System.out.println(mcData);

			ArrayList<RefrigerantsUD> rData = new ArrayList<RefrigerantsUD>();
//			rData.setFacilityId(df.formatCellValue(sheet.getRow(17).getCell(1)));
			rData.get(0).setTypeACandRefEquip(df.formatCellValue(sheet.getRow(16).getCell(1)));
			rData.get(0).setRefUsed(df.formatCellValue(sheet.getRow(17).getCell(1)));
			rData.get(0).setRefInvtryBgnYear(df.formatCellValue(sheet.getRow(18).getCell(1)));
			rData.get(0).setRefInvtryEndYear(df.formatCellValue(sheet.getRow(19).getCell(1)));
			rData.get(0).setRefPurchased(df.formatCellValue(sheet.getRow(20).getCell(1)));
			rData.get(0).setRefReturnedByUsers(df.formatCellValue(sheet.getRow(21).getCell(1)));
			rData.get(0).setRefReturnedRecycling(df.formatCellValue(sheet.getRow(22).getCell(1)));
			rData.get(0).setRefChargedEquipment(df.formatCellValue(sheet.getRow(23).getCell(1)));
			rData.get(0).setRefDelivered(df.formatCellValue(sheet.getRow(24).getCell(1)));
			rData.get(0).setRefReturnedProducers(df.formatCellValue(sheet.getRow(25).getCell(1)));
			rData.get(0).setRefSentRecycling(df.formatCellValue(sheet.getRow(26).getCell(1)));
			rData.get(0).setRefSentDestruction(df.formatCellValue(sheet.getRow(27).getCell(1)));
			rData.get(0).setNameplateCap(df.formatCellValue(sheet.getRow(28).getCell(1)));
			rData.get(0).setParticalCharge(df.formatCellValue(sheet.getRow(29).getCell(1)));
			rData.get(0).setFullCharge(df.formatCellValue(sheet.getRow(30).getCell(1)));
			data.setRefrigerants(rData);

//			System.out.println(rData);

			ArrayList<PurchasedElectricityUD> pData = new ArrayList<PurchasedElectricityUD>();
//			pData.setFacilityId(df.formatCellValue(sheet.getRow(34).getCell(1)));
			pData.get(0).setCalcAppr(df.formatCellValue(sheet.getRow(32).getCell(1)));
			pData.get(0).setTypeEF(df.formatCellValue(sheet.getRow(33).getCell(1)));
			pData.get(0).setCustomEF(df.formatCellValue(sheet.getRow(34).getCell(1)));
			pData.get(0).setAmtElecConsumption(df.formatCellValue(sheet.getRow(35).getCell(1)));
			pData.get(0).setUnits(df.formatCellValue(sheet.getRow(36).getCell(1)));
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