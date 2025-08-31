package az.edu.turing.springdemo2.service;

import static az.edu.turing.springdemo2.exception.constant.ErrorCode.DATA_NOT_FOUND;
import static az.edu.turing.springdemo2.exception.constant.ErrorCode.USER_NOT_FOUND;
import static az.edu.turing.springdemo2.exception.constant.ErrorMessage.DATA_NOT_FOUND_MESSAGE;

import az.edu.turing.springdemo2.config.ApplicationProperties;
import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.dao.repository.UserRepository;
import az.edu.turing.springdemo2.exception.DataNotFoundException;
import az.edu.turing.springdemo2.mapper.UserMapper;
import az.edu.turing.springdemo2.model.UserCreationReq;
import az.edu.turing.springdemo2.model.UserDto;
import az.edu.turing.springdemo2.util.MessageSourceUtil;
import java.util.List;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
public class UserService {

    private final String env;
    private final ApplicationProperties applicationProperties;
    private final MessageSourceUtil messageSourceUtil;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(@Value("${spring.application.env}") String env,
                       ApplicationProperties applicationProperties,
                       MessageSourceUtil messageSourceUtil, UserRepository userRepository, UserMapper userMapper) {
        this.env = env;
        this.applicationProperties = applicationProperties;
        this.messageSourceUtil = messageSourceUtil;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    // ms-user
    // ms-account, ms-card

    public List<UserDto> getAllUser() {
        List<UserEntity> userEntities = userRepository.findAll();// 5 5
        return userMapper.toDtos(userEntities);
    }

    // user-1 login -> getAll
    // user-2 -> getUserDetails


    public UserDto getUserById(Long id, String lang) {
        log.info("Getting user by id and lang: {}, {}", id, lang); //
        UserEntity userEntity = userRepository.findById(id) // userEn
                .orElseThrow(() -> new DataNotFoundException(USER_NOT_FOUND, DATA_NOT_FOUND_MESSAGE));
        return userMapper.toDto(userEntity);
    }

    // US -> client

    @Transactional
    public void createUser(UserCreationReq user) {
        UserEntity userEntity = userMapper.toEntity(user);
        log.info("before saved user {}", userEntity);
        UserEntity savedEntity = userRepository.save(userEntity);
        //userAddressRepository.save(addressEntity)
        log.info("after save user {}", savedEntity);
    }


    public void updateUser(Long id, UserCreationReq user) {
        UserEntity userEntity = findUserById(id);
        userMapper.toEntity(user, userEntity);
        userRepository.save(userEntity);

    }

    private UserEntity findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException(DATA_NOT_FOUND, DATA_NOT_FOUND_MESSAGE));
    }

    @SneakyThrows
    public void sendNotification(UserEntity userEntity) {
        //ToDo will send some notification
        log.info("Sending notification for user {}", userEntity.getId()); // 1 - 3 // 30 1.5 6M

        Thread.sleep(5000);
    }
}
