package org.staj.task4springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.staj.task4springboot.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
