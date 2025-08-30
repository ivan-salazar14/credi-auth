package co.com.crediauth.api.mapper;

import co.com.crediauth.api.dtos.createUserDto;
import co.com.crediauth.api.dtos.userDto;
import co.com.crediauth.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {
    UserDtoMapper INSTANCE = Mappers.getMapper(UserDtoMapper.class);

    @Mapping(target = "datebirth", source = "datebirth", qualifiedByName = "toDate")
    User toModel(createUserDto dto);

    @Mapping(target = "datebirth", source = "datebirth", dateFormat = "yyyy-MM-dd")
    userDto toResponseDto(User user);

    @Named("toDate")
    default Date toDate(LocalDate localDate) {
        return localDate != null 
            ? Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()) 
            : null;
    }
}
