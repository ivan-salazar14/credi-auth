package co.com.crediauth.r2dbc.repository;

import co.com.crediauth.model.user.User;
import co.com.crediauth.model.user.gateways.UserRepository;
import co.com.crediauth.r2dbc.MyReactiveRepository;
import co.com.crediauth.r2dbc.entity.UserEntity;
import co.com.crediauth.r2dbc.helper.ReactiveAdapterOperations;
import co.com.crediauth.r2dbc.helper.MapperUtil;
import lombok.extern.slf4j.Slf4j;
import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.math.BigInteger;

/**
 * Reactive implementation of UserRepository using R2DBC with PostgreSQL.
 * Extends ReactiveAdapterOperations to reduce boilerplate code.
 */
@Slf4j
@Repository
public class UserRepositoryAdapter extends ReactiveAdapterOperations<User, UserEntity, BigInteger, MyReactiveRepository> 
    implements UserRepository {

    private final MyReactiveRepository repository;
    private final MapperUtil mapperUtil;

    public UserRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper, MapperUtil mapperUtil) {
        super(repository, mapper != null ? mapper : new ObjectMapperImp(), entity -> mapperUtil.map(entity, User.class));
        this.repository = repository;
        this.mapperUtil = mapperUtil;
    }

    @Override
    public Mono<User> save(User user) {
        log.debug("Saving user with email: {}", user.getEmail());
        UserEntity entity = mapperUtil.map(user, UserEntity.class);
        
        if (entity.getId() == null) {
            entity.setId(BigInteger.valueOf(System.currentTimeMillis()));
        }

        return repository.save(entity)
            .map(savedEntity -> mapperUtil.map(savedEntity, User.class));
    }

    @Override
    public Mono<User> findByEmail(String email) {
        log.debug("Finding user by email: {}", email);
        return repository.findByEmail(email)
            .map(entity -> mapperUtil.map(entity, User.class));
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        log.debug("Checking if user exists with email: {}", email);
        return repository.findByEmail(email).hasElement();
    }

    @Override
    public Mono<User> findById(String id) {
        log.debug("Finding user by ID: {}", id);
        return repository.findById(new BigInteger(id))
            .map(entity -> mapperUtil.map(entity, User.class));
    }

    @Override
    public Mono<Void> deleteById(String id) {
        log.debug("Deleting user with id: {}", id);
        return repository.deleteById(new BigInteger(id));
    }
}
