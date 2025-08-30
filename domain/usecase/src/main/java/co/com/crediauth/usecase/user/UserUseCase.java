package co.com.crediauth.usecase.user;

import co.com.crediauth.model.user.User;
import co.com.crediauth.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import java.util.logging.Level;
import java.util.logging.Logger;

@RequiredArgsConstructor
public class UserUseCase {
    private static final Logger logger = Logger.getLogger(UserUseCase.class.getName());
    
    private final UserRepository userRepository;

    /**
     * Registers a new user in the system after validating email uniqueness.
     * 
     * @param user The user to register
     * @return A Mono containing the registered user with its generated ID
     * @throws IllegalArgumentException if a user with the same email already exists
     */
    public Mono<User> registerUser(User user) {
        logger.log(Level.FINE, "Registering user with email: {0}", user.getEmail());
        return userRepository.existsByEmail(user.getEmail())
            .flatMap(exists -> {
                if (exists) {
                    return Mono.error(new IllegalArgumentException("Email already in use"));
                }
                return userRepository.save(user)
                    .doOnSuccess(u -> logger.log(Level.INFO, "User registered successfully with ID: {0}", u.getId()))
                    .doOnError(error -> logger.log(Level.SEVERE, "Error saving user: {0}", error.getMessage()));
            });
    }
    
    /**
     * Retrieves a user by their unique identifier.
     *
     * @param id The ID of the user to find
     * @return A Mono containing the user if found, or empty if not found
     */
    public Mono<User> findById(String id) {
        logger.log(Level.FINE, "Looking up user by ID: {0}", id);
        return userRepository.findById(id)
            .doOnSuccess(user -> {
                if (user != null) {
                    logger.log(Level.FINE, "Found user with ID: {0}", id);
                } else {
                    logger.log(Level.FINE, "No user found with ID: {0}", id);
                }
            });
    }
    
    /**
     * Retrieves a user by their email address.
     *
     * @param email The email address of the user to find
     * @return A Mono containing the user if found, or empty if not found
     */
    public Mono<User> findByEmail(String email) {
        logger.log(Level.FINE, "Looking up user by email: {0}", email);
        return userRepository.findByEmail(email)
            .doOnSuccess(user -> {
                if (user != null) {
                    logger.log(Level.FINE, "Found user with email: {0}", email);
                } else {
                    logger.log(Level.FINE, "No user found with email: {0}", email);
                }
            });
    }
    
    /**
     * Deletes a user by their ID.
     *
     * @param id The ID of the user to delete
     * @return A Mono that completes when the user has been deleted
     */
    public Mono<Void> deleteUser(String id) {
        logger.log(Level.FINE, "Deleting user with ID: {0}", id);
        return userRepository.deleteById(id)
            .doOnSuccess(v -> logger.log(Level.INFO, "Successfully deleted user with ID: {0}", id))
            .doOnError(e -> logger.log(Level.SEVERE, "Error deleting user with ID {0}: {1}", new Object[]{id, e.getMessage()}));
    }
}
