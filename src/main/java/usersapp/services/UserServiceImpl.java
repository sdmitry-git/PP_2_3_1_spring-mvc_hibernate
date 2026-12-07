package usersapp.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import usersapp.dao.UserRepository;
import usersapp.model.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public List<User> index() {
        return userRepository.findAll();
    }

    @Override
    public User show(int id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(User user) {
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void update(int id, User updateUser) {
        User userUpdate = show(id);
        userUpdate.setName(updateUser.getName());
        userUpdate.setLastName(updateUser.getLastName());
        userUpdate.setAge(updateUser.getAge());
        userRepository.save(userUpdate);
    }

    @Override
    @Transactional
    public void delete(int id) {
        userRepository.deleteById(id);
    }
}
