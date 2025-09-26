package E.digest.myfirstProject.service;

import E.digest.myfirstProject.entity.User;
import E.digest.myfirstProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// controller --> service --> repository --> entity
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Save or update entry
    public User saveEntry(User user) {
        return userRepository.save(user);
    }

    // Get all entries
    public List<User> getAll() {
        return userRepository.findAll();
    }

    // Find entry by ID (ObjectId)
    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }

    // Delete entry by ID
    public User deleteById(String id) {
        userRepository.deleteById(id);
        return null;
    }

    // Find by userName (unwrap Optional here for simplicity)
    public User findByUserName(String userName) {
        return userRepository.findByUserName(userName).orElse(null);
    }
}

