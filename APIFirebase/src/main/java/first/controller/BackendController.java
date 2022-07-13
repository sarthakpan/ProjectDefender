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

@RestController
public class BackendController extends BaseController {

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
		efData = EmissionFactorRepositoryFirebase.findByVersion("1.0").collectList().block();

		conversionsData = new ArrayList<Conversions>();
		conversionsData = ConversionsRepositoryFirebase.findAll().collectList().block();

		businessData = new ArrayList<Business>();
		businessData = BusinessRepositoryFirebase.findAll().collectList().block();

		// Auto create documents for business collection of new company

		return null;
	}





}
