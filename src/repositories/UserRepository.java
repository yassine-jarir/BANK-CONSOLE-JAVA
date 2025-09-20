package repositories;

import models.User;
import java.util.Map;

public interface UserRepository {
    void save(User user);
    User findByEmail(String email);
    boolean existsByEmail(String email);
    Map<String, User> getAllUsers();
}
