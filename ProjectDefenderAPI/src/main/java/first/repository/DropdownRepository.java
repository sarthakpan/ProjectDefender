package first.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import first.model.Dropdown;

@Component
public interface DropdownRepository extends MongoRepository<Dropdown, String> {

}
