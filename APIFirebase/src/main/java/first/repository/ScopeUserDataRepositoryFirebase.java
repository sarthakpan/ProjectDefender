package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import first.model.ScopeUserData;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@Repository
public interface ScopeUserDataRepositoryFirebase extends FirestoreReactiveRepository<ScopeUserData> {
	public Flux<ScopeUserData> findByuserId(String userId);

	public Mono<ScopeUserData> findById(String Id);

	public Flux<ScopeUserData> findBycompanyId(String companyId);

	public Flux<ScopeUserData> findByparentCompanyName(String parentCompanyName);

	public Flux<ScopeUserData> findByFacilityNameAndCompanyId(String facilityName, String companyId);
}
