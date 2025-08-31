package az.edu.turing.springdemo2.service;

import static az.edu.turing.springdemo2.common.TestConstants.USER_DTO;
import static az.edu.turing.springdemo2.common.TestConstants.USER_ENTITY;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.dao.repository.UserRepository;
import az.edu.turing.springdemo2.exception.DataNotFoundException;
import az.edu.turing.springdemo2.exception.constant.ErrorCode;
import az.edu.turing.springdemo2.exception.constant.ErrorMessage;
import az.edu.turing.springdemo2.mapper.UserMapper;
import az.edu.turing.springdemo2.mapper.UserMapperImpl;
import az.edu.turing.springdemo2.model.UserDto;
import az.edu.turing.springdemo2.model.enums.UserStatus;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {


    @Mock
    private UserRepository userRepository; // fake


    @Spy
    private UserMapper userMapper = new UserMapperImpl();

    private UserService userService;

    @BeforeEach
    void setUp(){
        userService = new UserService(
                "test", null, null, userRepository, userMapper
        );
    }




    @Test
    void test_getUserById_ReturnSuccess() {
        //when


        Mockito.when(userRepository.findById(anyLong())).thenReturn(Optional.of(USER_ENTITY));
        Mockito.when(userMapper.toDto(any(UserEntity.class))).thenReturn(USER_DTO);

        //act
        UserDto actualUser = userService.getUserById(anyLong(), "en");

        //verify
        Assertions.assertEquals(USER_DTO, actualUser);
        Assertions.assertEquals(USER_DTO.getId(), actualUser.getId());
        Assertions.assertEquals(USER_DTO.getFullName(), actualUser.getFullName());
        verify(userRepository).findById(anyLong());
        verify(userMapper, times(1)).toDto(any(UserEntity.class));


    }

    @Test
    void test_getUserById_ThrowsDataNotFoundException() {

        //Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(USER_ENTITY));

        DataNotFoundException exception = Assertions.assertThrows(DataNotFoundException.class, () -> {
                    userService.getUserById(1L, "en");
                }
        );

        Assertions.assertEquals(ErrorCode.USER_NOT_FOUND, exception.getErrorCode());
        Assertions.assertEquals(ErrorMessage.DATA_NOT_FOUND_MESSAGE, exception.getMessage());


    }

}
