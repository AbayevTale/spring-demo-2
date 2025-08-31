package az.edu.turing.springdemo2.common;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.model.UserDto;
import az.edu.turing.springdemo2.model.enums.UserStatus;
import java.time.LocalDateTime;

public interface TestConstants {


    UserEntity USER_ENTITY = UserEntity.builder()
            .id(1L)
            .name("Test")
            .surname("Test")
            .status(UserStatus.ACTIVE)
            .createdAt(LocalDateTime.now())
            .build();

    UserDto USER_DTO = UserDto.builder()
            .id(1L)
            .name("Test")
            .surname("Test")
            .status(UserStatus.ACTIVE)
            .build();
}
