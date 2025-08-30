package co.com.crediauth.r2dbc;

import co.com.crediauth.model.user.User;
import co.com.crediauth.r2dbc.entity.UserEntity;
import co.com.crediauth.r2dbc.helper.ReactiveAdapterOperations;
import co.com.crediauth.r2dbc.helper.MapperUtil;
import lombok.extern.slf4j.Slf4j;
import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.math.BigInteger;
import java.util.UUID;

/**
 * Adapter for MyReactiveRepository that handles the conversion between User domain model and UserEntity.
 * This class extends ReactiveAdapterOperations to provide common CRUD operations.
 */
@Slf4j
@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<User, UserEntity, BigInteger, MyReactiveRepository> {

    private final MyReactiveRepository repository;
    private final MapperUtil mapperUtil;

    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper, MapperUtil mapperUtil) {
        super(repository, mapper != null ? mapper : new ObjectMapperImp(), entity -> mapperUtil.map(entity, User.class));
        this.repository = repository;
        this.mapperUtil = mapperUtil;
    }

    @Override
    public Mono<User> save(User user) {
        log.debug("Saving user with email: {}", user.getEmail());
        UserEntity entity = mapperUtil.map(user, UserEntity.class);
        
        if (entity.getId() == null) {
            entity.setId(new BigInteger(UUID.randomUUID().toString().replace("-", ""), 16));
        }

        return repository.save(entity)
            .map(savedEntity -> mapperUtil.map(savedEntity, User.class));
    }

    /**
     * Finds a user by email.
     *
     * @param email the email to search for
     * @return a Mono emitting the user if found, or empty if not found
     */
    public Mono<User> findByEmail(String email) {
        log.debug("Finding user by email: {}", email);
        return repository.findByEmail(email)
            .map(entity -> mapperUtil.map(entity, User.class));
    }

    /**
     * Finds a user by ID.
     *
     * @param id the user ID to search for
     * @return a Mono emitting the user if found, or empty if not found
     */
    public Mono<User> findById(String id) {
        log.debug("Finding user by ID: {}", id);
        return repository.findById(new BigInteger(id))
            .map(entity -> mapperUtil.map(entity, User.class));
    }

    /**
     * Checks if a user with the given email exists.
     *
     * @param email the email to check
     * @return a Mono emitting true if a user with the email exists, false otherwise
     */
    public Mono<Boolean> existsByEmail(String email) {
        log.debug("Checking if user exists with email: {}", email);
        return repository.existsByEmail(email);
    }
}
