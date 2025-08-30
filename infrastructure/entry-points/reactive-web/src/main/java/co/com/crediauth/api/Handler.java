package co.com.crediauth.api;

import co.com.crediauth.api.dtos.createUserDto;
import co.com.crediauth.model.user.User;
import co.com.crediauth.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.server.ResponseStatusException;
import co.com.crediauth.api.mapper.UserDtoMapper;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final UserUseCase userUseCase;
    private final UserDtoMapper userDtoMapper;
    private final Validator validator;

    public Mono<ServerResponse> createUser(ServerRequest request) {
        return request.bodyToMono(createUserDto.class)
            .flatMap(dto -> {
                Errors errors = new BeanPropertyBindingResult(dto, createUserDto.class.getName());
                validator.validate(dto, errors);
                
                if (errors.hasErrors()) {
                    return Mono.error(new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, 
                        "Validation failed: " + errors.getAllErrors()
                    ));
                }
                
                return userUseCase.registerUser(userDtoMapper.toModel(dto))
                    .map(userDtoMapper::toResponseDto)
                    .flatMap(userDto -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(userDto)
                    );
            });
    }
}
