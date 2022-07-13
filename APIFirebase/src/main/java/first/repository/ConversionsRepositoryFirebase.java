package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;

import first.model.Conversions;
import reactor.core.publisher.Flux;

public interface ConversionsRepositoryFirebase extends FirestoreReactiveRepository<Conversions> {
	public Flux<Conversions> findByLookupName(String lookupName);
}
