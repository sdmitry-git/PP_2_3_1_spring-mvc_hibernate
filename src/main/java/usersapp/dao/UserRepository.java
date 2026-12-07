package usersapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import usersapp.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}
