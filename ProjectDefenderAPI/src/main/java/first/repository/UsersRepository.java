package first.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Users;

@Component
public interface UsersRepository extends MongoRepository<Users, String> {
	public Optional<Users> findById(String userId);

	public List<Users> findByemailId(String email);

	public List<Users> findBycompanyId(String companyId);

	public boolean existsByemailId(String emailId);

	public Users findByEmailIdAndPassword(String emailId, String password);

	public Users findByIdAndCompanyId(String Id, String companyId);
}
