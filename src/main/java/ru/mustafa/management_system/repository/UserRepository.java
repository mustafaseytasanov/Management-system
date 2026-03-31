package ru.mustafa.management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mustafa.management_system.model.User;

/**
 * Repository UserRepository.
 * @author Mustafa
 * @version 1.0.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
