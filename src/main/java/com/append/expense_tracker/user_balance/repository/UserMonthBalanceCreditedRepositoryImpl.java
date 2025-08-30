package com.append.expense_tracker.user_balance.repository;


import com.append.expense_tracker.user_balance.entity.UserMonthBalanceCredited;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class UserMonthBalanceCreditedRepositoryImpl implements UserMonthBalanceCreditedRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public UserMonthBalanceCredited save(UserMonthBalanceCredited entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
            return entity;
        } else {
            return entityManager.merge(entity);
        }
    }

    @Override
    public Optional<UserMonthBalanceCredited> findById(Long id) {
        UserMonthBalanceCredited entity = entityManager.find(UserMonthBalanceCredited.class, id);
        return Optional.ofNullable(entity);
    }

    @Override
    public List<UserMonthBalanceCredited> findAll() {
        return entityManager.createQuery("SELECT u FROM UserMonthBalanceCredited u", UserMonthBalanceCredited.class)
                .getResultList();
    }

    @Override
    public void deleteById(Long id) {
        findById(id).ifPresent(entityManager::remove);
    }
}
