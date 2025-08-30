package co.com.crediauth.api;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import co.com.crediauth.usecase.user.UserUseCase;
import co.com.crediauth.api.dtos.userDto;
import co.com.crediauth.model.user.User;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;
import org.mockito.Mockito;
import org.mockito.ArgumentMatchers;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Date;

@ContextConfiguration(classes = {RouterRest.class, Handler.class})
@WebFluxTest
class RouterRestTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private UserUseCase userUseCase;

    @MockBean
    private co.com.crediauth.api.mapper.UserDtoMapper userDtoMapper;

    @Test
    void testListenPOSTUseCase() {
        User user = new User(BigInteger.ONE, "test", "test@test.com", "test", new Date(), "test", "test", 1.0);
        Mockito.when(userUseCase.registerUser(ArgumentMatchers.any(User.class)))
                .thenReturn(Mono.just(user));
        userDto userResponseDto = new userDto(1L, "test", "test@test.com", "test", "test", 1.0, LocalDate.now());
        Mockito.when(userDtoMapper.toResponseDto(ArgumentMatchers.any(User.class))).thenReturn(userResponseDto);
        Mockito.when(userDtoMapper.toModel(ArgumentMatchers.any(co.com.crediauth.api.dtos.createUserDto.class))).thenReturn(user);

        webTestClient.post()
                .uri("/api/v1/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"test\",\"email\":\"test@test.com\",\"password\":\"test\"}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody(String.class)
                .value(userResponse -> {
                            Assertions.assertThat(userResponse).isNotEmpty();
                        }
                );
    }
}
