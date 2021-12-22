package first.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Conversions;

@Component
public interface ConversionsRepository extends MongoRepository<Conversions, String> {
	public List<Conversions> findByLookupName(String lookupName);
}