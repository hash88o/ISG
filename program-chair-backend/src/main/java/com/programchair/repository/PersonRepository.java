package com.programchair.repository;

import com.programchair.entity.inheritance.single_table.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    
    Optional<Person> findByEmail(String email);
    
    List<Person> findByName(String name);
    
    @Query("SELECT p FROM Person p WHERE TYPE(p) = :personType")
    List<Person> findByPersonType(@Param("personType") Class<? extends Person> personType);
}