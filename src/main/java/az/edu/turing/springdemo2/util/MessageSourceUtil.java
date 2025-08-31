package az.edu.turing.springdemo2.util;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.dao.repository.UserRepository;
import az.edu.turing.springdemo2.model.enums.UserStatus;
import java.util.Locale;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class MessageSourceUtil {

    private final MessageSource messageSource;
    private final UserRepository userRepository;

    public String getMessage(String key, Locale locale) {
        return messageSource.getMessage(key, null, locale);
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void changeStatus(UserStatus userStatus) {
        Optional<UserEntity> byId = userRepository.findById(1L);
        userRepository.save(byId.orElse(null));
        //user
        if (userStatus.equals(UserStatus.ACTIVE)) {
            throw new RuntimeException();
        }

        // changed status
    }
}
