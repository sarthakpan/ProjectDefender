package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;
import org.springframework.stereotype.Component;

import first.model.Dropdown;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public interface DropdownRepositoryFirebase extends FirestoreReactiveRepository<Dropdown> {
	public Flux<Dropdown> findAll();

	public Mono<Dropdown> findById();
}
