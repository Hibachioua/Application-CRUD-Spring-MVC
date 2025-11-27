package fr.ubo.djf.dao;

import fr.ubo.djf.model.User;
import java.util.List;
import java.util.Optional;

public interface UserDao {
    List<User> findAll();
    Optional<User> findById(Long id);
    User save(User user);
    User update(User user);
    void deleteById(Long id);
}