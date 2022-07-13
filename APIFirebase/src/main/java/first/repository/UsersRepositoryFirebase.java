package first.repository;

import org.springframework.cloud.gcp.data.firestore.FirestoreReactiveRepository;
import org.springframework.stereotype.Component;

import first.model.Users;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public interface UsersRepositoryFirebase extends FirestoreReactiveRepository<Users> {

	public Mono<Users> findById(String userId);

	public Flux<Users> findAll();

	public Flux<Users> findByemailId(String email);

	public Flux<Users> findBycompanyId(String companyId);

	public Mono<Boolean> existsByemailId(String emailId);

	public Mono<Users> findByEmailIdAndPassword(String emailId, String password);

	public Mono<Users> findByIdAndCompanyId(String Id, String companyId); // not working
}