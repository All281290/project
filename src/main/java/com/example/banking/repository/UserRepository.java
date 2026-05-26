package com.example.banking.repository;

import com.example.banking.entity.User;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("select distinct u from User u "
            + "left join u.emails e "
            + "left join u.phones p "
            + "where (:dateOfBirth is null or u.dateOfBirth > :dateOfBirth) "
            + "and (:phone is null or p.phone = :phone) "
            + "and (:name is null or lower(u.name) like lower(concat(:name, '%'))) "
            + "and (:email is null or lower(e.email) = lower(:email))")
    Page<User> search(@Param("dateOfBirth") LocalDate dateOfBirth,
                      @Param("phone") String phone,
                      @Param("name") String name,
                      @Param("email") String email,
                      Pageable pageable);

    @Query("select u from User u join u.emails e where lower(e.email) = lower(:email)")
    Optional<User> findByEmail(@Param("email") String email);

    @Query("select u from User u join u.phones p where p.phone = :phone")
    Optional<User> findByPhone(@Param("phone") String phone);
}
