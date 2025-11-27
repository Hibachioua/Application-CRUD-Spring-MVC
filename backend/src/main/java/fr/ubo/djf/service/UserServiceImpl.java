package fr.ubo.djf.service;

import fr.ubo.djf.dao.UserDao;
import fr.ubo.djf.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userDao.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User createUser(User user) {
        // Validation métier
        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        return userDao.save(user);
    }

    @Override
    public User updateUser(Long id, User user) {
        getUserById(id);
        user.setId(id);
        return userDao.update(user);
    }

    @Override
    public void deleteUser(Long id) {
        getUserById(id);
        userDao.deleteById(id);
    }
}