package first.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Company;

@Component
public interface CompanyRepository extends MongoRepository<Company, String> {
	public List<Company> findByparentCompanyName(String parentCompanyName);
}
