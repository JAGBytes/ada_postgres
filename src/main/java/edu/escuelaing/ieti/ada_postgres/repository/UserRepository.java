package edu.escuelaing.ieti.ada_postgres.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.escuelaing.ieti.ada_postgres.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
