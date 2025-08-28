package co.com.crediauth.model.user.gateways;

import co.com.crediauth.model.user.User;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Mono<User> save(User user);
    Mono<User> getUserById(String id);
    Mono<User> getUserByEmail(String email);
    Mono<User> validateExistenceByEmail(String email);
}
