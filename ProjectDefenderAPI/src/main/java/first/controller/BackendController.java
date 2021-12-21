package first.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import first.formule.MobileCombustionFormule;
import first.model.Conversions;
import first.model.EmissionFactor;
import first.repository.ConversionsRepository;
import first.repository.EmissionFactorRepository;

@CrossOrigin(origins = "http://127.0.0.1:2700")
@RestController
@RequestMapping("/backend")
public class BackendController extends BaseController {

	@Autowired
	EmissionFactorRepository emissionFactorRepository;
	@Autowired
	ConversionsRepository ConversionsRepository;

	@Bean
	InitializingBean getInitialData() {
		System.out.println("\n\n\nInitializer:\n\n\n\n");

		efData = new ArrayList<EmissionFactor>();
		emissionFactorRepository.findByVersion("1.0").forEach(efData::add);

		conversionsData = new ArrayList<Conversions>();
		ConversionsRepository.findAll().forEach(conversionsData::add);

		return null;
	}

	@GetMapping("/test")
	public ResponseEntity<String> test() {

		MobileCombustionFormule ob = new MobileCombustionFormule("Distance Activity", "Motor Gasoline",
				"Gasoline Passenger Cars", 100, "km");
		System.out.print(ob.bioCo2Factor() + " " + ob.ch4Factor() + " " + ob.co2Factor() + " " + ob.n2oFactor());
		System.out.print(getTableData("Custom emission factor"));
		return new ResponseEntity<String>("It's working...!", HttpStatus.OK);
	}

	@GetMapping("/ef_ref")
	public <Refrigerants> ResponseEntity<List<Refrigerants>> gellAllEfRef() {
		return new ResponseEntity<>((List<Refrigerants>) efData.get(0).getRefrigerants(), HttpStatus.OK);
	}

	@GetMapping("/ef")
	public ResponseEntity<List<EmissionFactor>> getAllEmissionFactors(@RequestParam(required = false) String version) {
		try {
			efData = new ArrayList<EmissionFactor>();
			if (version == null)
				emissionFactorRepository.findAll().forEach(efData::add);
			else
				emissionFactorRepository.findByVersion(version).forEach(efData::add);

//			System.out.println(emissionFactorRepository.count());

			if (efData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(efData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/conversions")
	public ResponseEntity<List<Conversions>> getAllConversions(@RequestParam(required = false) String lookupName) {
		try {
			conversionsData = new ArrayList<Conversions>();
			if (lookupName == null)
				ConversionsRepository.findAll().forEach(conversionsData::add);

			if (conversionsData.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(conversionsData, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
