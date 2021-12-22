package first.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Business;

@Component
public interface BusinessRepository extends MongoRepository<Business, String> {
	public List<Business> findByCompanyId(String companyId);
}
