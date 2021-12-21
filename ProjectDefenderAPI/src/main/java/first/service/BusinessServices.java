package first.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import first.model.Business;
import first.repository.BusinessRepository;

@Transactional
@Service
public class BusinessServices {
	private final BusinessRepository businessRepository;

	public void addBusiness(Business business) {
		businessRepository.insert(business);
	}

	public BusinessServices(BusinessRepository businessRepository) {
		this.businessRepository = businessRepository;
	}

	public List<Business> getAllBusiness() {
		return businessRepository.findAll();
	}

}
