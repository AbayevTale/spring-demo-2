package az.edu.turing.springdemo2.dao.repository;

import az.edu.turing.springdemo2.dao.entity.UserEntity;
import az.edu.turing.springdemo2.model.enums.UserStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

   // @Query("select  u from UserEntity u join fetch UserAddressEntity ua where u.id = :id")
    Optional<UserEntity> findById(Long id);

    List<UserEntity> findUserByCreatedAtBeforeAndCreatedAtAfter(LocalDateTime createdAt, LocalDateTime createdAtAfter);

    List<UserEntity> findUserByStatusAndUpdatedAtIsBefore(UserStatus status, LocalDateTime updatedAt);

}
