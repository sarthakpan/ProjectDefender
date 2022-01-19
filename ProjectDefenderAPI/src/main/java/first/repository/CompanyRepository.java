package first.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Company;

@Component
public interface CompanyRepository extends MongoRepository<Company, String> {

}
