package org.example.libraryjwtapplication.repository;

import org.example.libraryjwtapplication.entity.book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface bookrepository extends JpaRepository<book,Long> {
}
