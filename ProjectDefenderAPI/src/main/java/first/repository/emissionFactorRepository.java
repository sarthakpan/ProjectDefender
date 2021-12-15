package first.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import first.model.EmissionFactor;

public interface emissionFactorRepository extends MongoRepository<EmissionFactor, String> {
	public List<EmissionFactor> findByVersion(String version);
}
