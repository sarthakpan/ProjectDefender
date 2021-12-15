package first.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import first.model.EmissionFactor;
import first.repository.emissionFactorRepository;

@CrossOrigin(origins = "http://127.0.0.1:2700")
@RestController
@RequestMapping("/api")
public class emissionFactorController {

	@Autowired
	emissionFactorRepository emissionFactorRepository;

	@GetMapping("/test")
	public ResponseEntity<String> test() {
		return new ResponseEntity<String>("It's working...!", HttpStatus.OK);
	}

	@GetMapping("/ef")
	public ResponseEntity<List<EmissionFactor>> getAllEmissionFactors(@RequestParam(required = false) String version) {
		try {
			List<EmissionFactor> refrigTable = new ArrayList<EmissionFactor>();
			if (version == null)
				emissionFactorRepository.findAll().forEach(refrigTable::add);
			else
				emissionFactorRepository.findByVersion(version).forEach(refrigTable::add);

//			System.out.println(emissionFactorRepository.count());

			if (refrigTable.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}

			return new ResponseEntity<>(refrigTable, HttpStatus.OK);
		} catch (Exception e) {
			System.out.print("Error!" + e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
