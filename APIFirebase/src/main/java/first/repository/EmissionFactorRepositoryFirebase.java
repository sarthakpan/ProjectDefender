package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;
import org.springframework.stereotype.Component;

import first.model.EmissionFactor;
import reactor.core.publisher.Flux;

@Component
public interface EmissionFactorRepositoryFirebase extends FirestoreReactiveRepository<EmissionFactor> {
	public Flux<EmissionFactor> findByVersion(String version);
}
