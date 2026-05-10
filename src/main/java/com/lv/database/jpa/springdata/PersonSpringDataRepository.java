package com.lv.database.jpa.springdata;

import com.lv.database.jpa.entity.PersonJpa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonSpringDataRepository extends JpaRepository<PersonJpa, Integer> {
}
