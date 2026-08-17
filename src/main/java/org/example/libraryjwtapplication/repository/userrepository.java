package org.example.libraryjwtapplication.repository;

import org.example.libraryjwtapplication.entity.user;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userrepository extends CrudRepository<user,Long> {
    public user findByUsername(String username);
}
