package services;
import repositories.UserRepository;
import models.User;
import java.util.UUID;

public class AuthService {
    private UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean register(String email, String password, String fullName, String address) {
        if (userRepository.existsByEmail(email)) {
            System.out.println("Email already registered.");
            return false;
        }

        String uniqueId = UUID.randomUUID().toString();

        User newUser = new User(uniqueId, fullName, email, address, password);
        userRepository.save(newUser);
        System.out.println("Registration successful!");
        return true;
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful!");
            return user;
        } else {
            System.out.println("Invalid email or password.");
            return null;
        }
    }

    public boolean updateProfile(User user, String newEmail, String newAddress, String newPassword, String newFullName) {
        if (newEmail != null && !newEmail.isEmpty()) {
            if (userRepository.existsByEmail(newEmail) && !user.getEmail().equals(newEmail)) {
                System.out.println("Email is already registered by another user.");
                return false;
            }
            user.setEmail(newEmail);
        }

        if (newAddress != null && !newAddress.isEmpty()) {
            user.setAddress(newAddress);
        }

        if (newPassword != null && newPassword.length() >= 6) {
            user.setPassword(newPassword);
        }

        if (newFullName != null && !newFullName.isEmpty()) {
            user.setFullName(newFullName);
        }

        System.out.println("Profile updated successfully!");
        return true;
    }
}
