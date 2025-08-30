package co.com.crediauth.r2dbc;

import co.com.crediauth.r2dbc.entity.UserEntity;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;
import java.math.BigInteger;

/**
 * Reactive repository for UserEntity operations.
 * Extends ReactiveCrudRepository for basic CRUD operations and adds custom query methods.
 */
public interface MyReactiveRepository extends ReactiveCrudRepository<UserEntity, BigInteger>, ReactiveQueryByExampleExecutor<UserEntity> {
    
    /**
     * Find a user by email.
     *
     * @param email the email to search for
     * @return a Mono emitting the user if found, or empty if not found
     */
    Mono<UserEntity> findByEmail(String email);
    
    /**
     * Save a user entity.
     *
     * @param user the user entity to save
     * @return a Mono emitting the saved user
     */
    /**
     * Check if a user with the given email exists.
     *
     * @param email the email to check
     * @return a Mono emitting true if a user with the email exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);
    
    @Override
    <S extends UserEntity> Mono<S> save(S user);
}
