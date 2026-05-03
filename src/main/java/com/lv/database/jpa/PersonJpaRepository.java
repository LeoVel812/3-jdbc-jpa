package com.lv.database.jpa;

import com.lv.database.jpa.entity.PersonJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PersonJpaRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public PersonJpa findById(int id) {
        return entityManager.find(PersonJpa.class, id);
    }

    public PersonJpa update(PersonJpa person) {
        return entityManager.merge(person);
    }

    public PersonJpa insert(PersonJpa person) {
        return entityManager.merge(person);
    }

    public void deleteById(int id) {
        PersonJpa person = findById(id);
        entityManager.remove(person);
    }

    public List<PersonJpa> findAll() {
        TypedQuery<PersonJpa> namedQuery =
                entityManager.createQuery("select p from PersonJpa p", PersonJpa.class);
        return namedQuery.getResultList();
    }

}
