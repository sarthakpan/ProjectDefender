package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;

import first.model.Business;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BusinessRepositoryFirebase extends FirestoreReactiveRepository<Business> {
	public Flux<Business> findByCompanyId(String companyId);

	public Mono<Boolean> existsByCompanyId(String id);
}
