package co.com.crediauth.model.user.gateways;

import co.com.crediauth.model.user.User;
import reactor.core.publisher.Mono;

/**
 * Port interface for user persistence operations.
 * Defines the contract for user data access operations that need to be implemented by the infrastructure layer.
 */
public interface UserRepository {
    
    /**
     * Saves a user entity.
     *
     * @param user the user to save
     * @return a Mono emitting the saved user, including any generated ID
     */
    Mono<User> save(User user);
    
    /**
     * Finds a user by their unique email address.
     *
     * @param email the email address to search for
     * @return a Mono emitting the found user, or empty if not found
     */
    Mono<User> findByEmail(String email);
    
    /**
     * Finds a user by their unique identifier.
     *
     * @param id the user ID to search for
     * @return a Mono emitting the found user, or empty if not found
     */
    Mono<User> findById(String id);
    
    /**
     * Checks if a user with the given email already exists.
     *
     * @param email the email to check
     * @return a Mono emitting true if a user with the email exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);
    
    /**
     * Deletes a user by their ID.
     *
     * @param id the ID of the user to delete
     * @return a Mono that completes when the user has been deleted
     */
    Mono<Void> deleteById(String id);
}
