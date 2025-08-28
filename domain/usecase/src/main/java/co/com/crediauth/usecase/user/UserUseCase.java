package co.com.crediauth.usecase.user;

import co.com.crediauth.model.user.User;
import co.com.crediauth.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
@RequiredArgsConstructor
public class UserUseCase {
    private final UserRepository userRepository;
    public Mono<User> saveUser(User user) {
        return userRepository.save(user);
    }
    public Mono<User> getUserById(String id) {
        return userRepository.getUserById(id);
    }
    public Mono<User> getUserByEmail(String email) {
        return userRepository.getUserByEmail(email);
    }
}
