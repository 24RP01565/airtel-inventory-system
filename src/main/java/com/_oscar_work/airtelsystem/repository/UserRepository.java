package com._oscar_work.airtelsystem.repository;

import com._oscar_work.airtelsystem.model.Usermodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Usermodel, Long> {
    Optional<Usermodel> findFirstByUsername(String username);
}
