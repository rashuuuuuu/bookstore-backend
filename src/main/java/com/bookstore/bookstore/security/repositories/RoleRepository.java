package com.bookstore.bookstore.security.repositories;

import com.bookstore.bookstore.security.entities.Role;
import com.bookstore.bookstore.security.entities.RoleEnum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends CrudRepository<Role, Integer> {
    Optional<Role> findByName(RoleEnum name);
}
