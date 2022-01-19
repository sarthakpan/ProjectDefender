package first.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import first.model.Business;

@Repository
public interface BusinessRepository extends MongoRepository<Business, String> {
	public Business findByCompanyId(String companyId);

	public boolean existsByCompanyId(String id);
}
