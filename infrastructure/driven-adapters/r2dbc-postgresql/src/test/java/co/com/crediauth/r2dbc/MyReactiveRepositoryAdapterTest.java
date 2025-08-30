package co.com.crediauth.r2dbc;

import co.com.crediauth.model.user.User;
import co.com.crediauth.r2dbc.entity.UserEntity;
import co.com.crediauth.r2dbc.helper.MapperUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.data.domain.Example;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MyReactiveRepositoryAdapterTest {

    private MyReactiveRepositoryAdapter repositoryAdapter;

    @Mock
    private MyReactiveRepository repository;

    @Mock
    private MapperUtil mapperUtil;

    private final ObjectMapper objectMapper = new ObjectMapperImp();
    private final BigInteger userId = BigInteger.valueOf(1);
    private final String userEmail = "test@example.com";
    private User testUser;
    private UserEntity testUserEntity;

    @BeforeEach
    void setUp() {
        ObjectMapper objectMapper = new ObjectMapperImp();
        this.repositoryAdapter = new MyReactiveRepositoryAdapter(repository, objectMapper, mapperUtil);
        testUser = User.builder()
                .id(userId)
                .email(userEmail)
                .name("Test User")
                .datebirth(new Date())
                .phone("1234567890")
                .address("Test Address")
                .salaryBase(1000.0)
                .build();

        testUserEntity = UserEntity.builder()
                .id(userId)
                .email(userEmail)
                .name("Test User")
                .datebirth(LocalDate.now())
                .phone("1234567890")
                .address("Test Address")
                .salaryBase("1000.0")
                .build();
    }

    @Test
    void mustFindById() {
        when(repository.findById(userId)).thenReturn(Mono.just(testUserEntity));
        when(mapperUtil.map(testUserEntity, User.class)).thenReturn(testUser);

        Mono<User> result = repositoryAdapter.findById(userId);

        StepVerifier.create(result)
                .expectNextMatches(user -> 
                    user.getId().equals(userId) && 
                    user.getEmail().equals(userEmail))
                .verifyComplete();
    }

    @Test
    void mustSaveUser() {
        when(repository.save(any(UserEntity.class))).thenReturn(Mono.just(testUserEntity));
        when(mapperUtil.map(any(User.class), eq(UserEntity.class))).thenReturn(testUserEntity);
        when(mapperUtil.map(any(UserEntity.class), eq(User.class))).thenReturn(testUser);

        Mono<User> result = repositoryAdapter.save(testUser);

        StepVerifier.create(result)
                .expectNextMatches(user -> 
                    user.getId().equals(userId) && 
                    user.getEmail().equals(userEmail))
                .verifyComplete();
    }

    @Test
    void mustFindByEmail() {
        when(repository.findByEmail(userEmail)).thenReturn(Mono.just(testUserEntity));
        when(mapperUtil.map(testUserEntity, User.class)).thenReturn(testUser);

        Mono<User> result = repositoryAdapter.findByEmail(userEmail);

        StepVerifier.create(result)
                .expectNextMatches(user -> 
                    user.getId().equals(userId) && 
                    user.getEmail().equals(userEmail))
                .verifyComplete();
    }

    @Test
    void mustCheckIfEmailExists() {
        when(repository.existsByEmail(userEmail)).thenReturn(Mono.just(true));

        Mono<Boolean> result = repositoryAdapter.existsByEmail(userEmail);

        StepVerifier.create(result)
                .expectNext(true)
                .verifyComplete();
    }
}
