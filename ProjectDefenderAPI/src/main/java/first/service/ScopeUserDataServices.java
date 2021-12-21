package first.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import first.model.ScopeUserData;
import first.repository.ScopeUserDataRepository;

@Transactional
@Service
public class ScopeUserDataServices {
	private final ScopeUserDataRepository scopeUserDataRepository;

	public void addScopeUserData(ScopeUserData scopeUserData) {
		scopeUserDataRepository.insert(scopeUserData);
	}

	public ScopeUserDataServices(ScopeUserDataRepository scopeUserDataRepository) {
		this.scopeUserDataRepository = scopeUserDataRepository;
	}

	public List<ScopeUserData> getAllScopeUserData() {
		return scopeUserDataRepository.findAll();
	}

}
