package az.edu.turing.springdemo2.scheduler;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.dao.repository.UserRepository;
import az.edu.turing.springdemo2.model.enums.UserStatus;
import az.edu.turing.springdemo2.service.UserService;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserScheduler {

    private final UserService userService;
    private final UserRepository userRepository;

//
//    @SchedulerLock(name = "checkUserAndSendNotification",
//            lockAtLeastFor = "PT10S", lockAtMostFor = "PT15S")
//    @Scheduled(initialDelay = 1000, fixedDelay = 1000)
//    public void checkUserAndSendNotification(){
//
//        log.info("Start scheduler");
//        List<UserEntity> userEntities =
//                userRepository.findUserByStatusAndUpdatedAtIsBefore(UserStatus.ACTIVE, LocalDateTime.now().minusDays(10));
//
//        userEntities.forEach(userEntity -> {
//            userService.sendNotification(userEntity);
//        });
//        log.info("End scheduler");
//
//        //05.07 -> 24.07
////In progress -> completed
//        //current date last login > 5
//    }
//
//    // pod -> 2,
//
}
