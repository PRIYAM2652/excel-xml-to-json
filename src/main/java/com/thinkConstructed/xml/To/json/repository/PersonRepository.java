package com.thinkConstructed.xml.To.json.repository;

import com.thinkConstructed.xml.To.json.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
