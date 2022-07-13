package first.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RestController;

import first.model.Business;
import first.model.Conversions;
import first.model.EmissionFactor;
import first.repository.BusinessRepositoryFirebase;
import first.repository.CompanyRepositoryFirebase;
import first.repository.ConversionsRepositoryFirebase;
import first.repository.EmissionFactorRepositoryFirebase;

//@CrossOrigin(origins = "http://192.168.0.104:2700")
@RestController
//@RequestMapping("/backend")
public class BackendController extends BaseController {

//	@Autowired
//	EmissionFactorRepository emissionFactorRepository;
//	@Autowired
//	ConversionsRepository ConversionsRepository;
//	@Autowired
//	CompanyRepository CompanyRepository;
//	@Autowired
//	BusinessRepository BusinessRepository;
	@Autowired
	EmissionFactorRepositoryFirebase EmissionFactorRepositoryFirebase;
	@Autowired
	ConversionsRepositoryFirebase ConversionsRepositoryFirebase;
	@Autowired
	CompanyRepositoryFirebase CompanyRepositoryFirebase;
	@Autowired
	BusinessRepositoryFirebase BusinessRepositoryFirebase;

	@Bean
	InitializingBean getInitialData() {
		System.out.println("\n\n\nInitializer:\n\n\n\n");

		efData = new ArrayList<EmissionFactor>();
//		emissionFactorRepository.findByVersion("1.0").forEach(efData::add);
		efData = EmissionFactorRepositoryFirebase.findAll().collectList().block();
//		System.out.println(efData);

		conversionsData = new ArrayList<Conversions>();
//		ConversionsRepository.findAll().forEach(conversionsData::add);
		conversionsData = ConversionsRepositoryFirebase.findAll().collectList().block();
//		System.out.println(conversionsData);

		businessData = new ArrayList<Business>();
//		BusinessRepository.findAll().forEach(businessData::add);
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();
//		System.out.println(businessData);

		// Auto create documents for business collection of new company
//		for (Company comp : CompanyRepository.findAll()) {
//			if (!BusinessRepository.existsByCompanyId(comp.getId())) {
//				Business bobj = new Business();
//				bobj.setCompanyId(comp.getId());
//				BusinessRepository.save(bobj);
//			}
//		}

		return null;
	}

//	@GetMapping("/test")
//	public ResponseEntity<String> test() {
//		for (Company comp : CompanyRepository.findAll()) {
//			if (!BusinessRepository.existsById(comp.getId())) {
//				Business bobj = new Business();
//				bobj.setCompanyId(comp.getId());
//				BusinessRepository.save(bobj);
//			}
//		}
//		return new ResponseEntity<String>("It's working...!", HttpStatus.OK);
//	}

//	@GetMapping("/ef_ref")
//	public <Refrigerants> ResponseEntity<List<Refrigerants>> gellAllEfRef() {
//		return new ResponseEntity<>((List<Refrigerants>) efData.get(0).getRefrigerants(), HttpStatus.OK);
//	}

//	@GetMapping("/ef")
//	public ResponseEntity<List<EmissionFactor>> getAllEmissionFactors(@RequestParam(required = false) String version) {
//		try {
//			efData = new ArrayList<EmissionFactor>();
//			if (version == null)
//				emissionFactorRepository.findAll().forEach(efData::add);
//			else
//				emissionFactorRepository.findByVersion(version).forEach(efData::add);
//
////			System.out.println(emissionFactorRepository.count());
//
//			if (efData.isEmpty()) {
//				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//			}
//
//			return new ResponseEntity<>(efData, HttpStatus.OK);
//		} catch (Exception e) {
//			System.out.print("Error!" + e);
//			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//	}

//	@GetMapping("/conversions")
//	public ResponseEntity<List<Conversions>> getAllConversions(@RequestParam(required = false) String lookupName) {
//		try {
//			conversionsData = new ArrayList<Conversions>();
//			if (lookupName == null)
//				ConversionsRepository.findAll().forEach(conversionsData::add);
//
//			if (conversionsData.isEmpty()) {
//				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//			}
//
//			return new ResponseEntity<>(conversionsData, HttpStatus.OK);
//		} catch (Exception e) {
//			System.out.print("Error!" + e);
//			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//	}

}
