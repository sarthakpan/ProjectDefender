package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;

import first.model.Company;
import reactor.core.publisher.Flux;

public interface CompanyRepositoryFirebase extends FirestoreReactiveRepository<Company> {
	public Flux<Company> findAll();

	public Flux<Company> findByparentCompanyName(String parentCompanyName);
}
