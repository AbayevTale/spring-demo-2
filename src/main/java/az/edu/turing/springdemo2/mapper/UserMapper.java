package az.edu.turing.springdemo2.mapper;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.model.UserCreationReq;
import az.edu.turing.springdemo2.model.UserDto;
import java.util.List;
import org.mapstruct.AfterMapping;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring" )
public interface UserMapper {

    @Mapping(target = "fullName", source = "userEntity", qualifiedByName = "getFullName")
    @Mapping(target = "createdAt", expression = "java(userEntity.getCreatedAt().toString())")
    UserDto toDto(UserEntity userEntity);

    List<UserDto> toDtos(List<UserEntity> userEntities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", source = "status", defaultValue = "ACTIVE")
    UserEntity toEntity(UserDto userDto);

    @Mapping(target = "name", source = "firstName")
    @Mapping(target = "status", constant = "ACTIVE")
    UserEntity toEntity(UserCreationReq req);



    void toEntity(UserCreationReq req, @MappingTarget UserEntity userEntity);

    @Named("getFullName")
    default String getFullName(UserEntity entity) {
        return entity.getName() + " " + entity.getSurname();
    }

}
