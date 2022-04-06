package first.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.ScopeUserData;

@Component
public interface ScopeUserDataRepository extends MongoRepository<ScopeUserData, String> {
	public List<ScopeUserData> findByuserId(String userId);

	public Optional<ScopeUserData> findById(String Id);

	public List<ScopeUserData> findBycompanyId(String companyId);

	public List<ScopeUserData> findByparentCompanyName(String parentCompanyName);

	public List<ScopeUserData> findByFacilityNameAndCompanyId(String facilityName, String companyId);
}
