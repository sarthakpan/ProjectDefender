package first.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.ScopeUserData;

@Component
public interface ScopeUserDataRepository extends MongoRepository<ScopeUserData, String> {
	public List<ScopeUserData> findByuserId(String userId);

	public List<ScopeUserData> findBycompanyId(String companyId);
}
