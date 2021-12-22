package first.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import first.model.Users;
import first.repository.UsersRepository;

@Transactional
@Service
public class UsersServices {
	private final UsersRepository usersRepository;

	public void addUser(Users user) {
		usersRepository.insert(user);
	}

	public UsersServices(UsersRepository usersRepository) {
		this.usersRepository = usersRepository;
	}

	public List<Users> getAllUsers() {
		return usersRepository.findAll();
	}

}
