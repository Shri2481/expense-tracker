package com.append.expense_tracker.users.repository;

import com.append.expense_tracker.users.entity.UserEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class UserRepositoryImpl implements UserRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public UserEntity save(UserEntity user) {
        if (user.getUserId() == null) {
            entityManager.persist(user);
            return user;
        } else {
            return entityManager.merge(user);
        }
    }

    @Override
    public Optional<UserEntity> findById(Long userId) {
        UserEntity user = entityManager.find(UserEntity.class, userId);
        return Optional.ofNullable(user);
    }

    @Override
    public List<UserEntity> findAll() {
        return entityManager.createQuery("SELECT u FROM UserEntity u", UserEntity.class).getResultList();
    }

    @Override
    public void deleteById(Long userId) {
        findById(userId).ifPresent(entityManager::remove);
    }

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        List<UserEntity> users = entityManager
                .createQuery("SELECT u FROM UserEntity u WHERE u.username = :username", UserEntity.class)
                .setParameter("username", username)
                .getResultList();
        if (users.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(users.get(0));
    }

    @Override
    public UserEntity findByUsernameAndPassword(String username, String password) {
    	UserEntity users = entityManager.createQuery(
                        "SELECT u FROM UserEntity u WHERE u.username = :username AND u.password = :password", UserEntity.class)
                .setParameter("username", username)
                .setParameter("password", password)
                .getSingleResult();

        
        return users;
    }

    @Override
    public List<Object[]> getUsers() {

        List<Object[]> userList =  entityManager.createQuery("select userId,username from UserEntity u order by 1 desc").getResultList();

        return userList;

    }

    @Override
    public Object[] getUserBalance(Long userId) {
        if (!userHasBalanceRecords(userId)) {
            return null; 
        }
        return getTheUserBalance(userId);
    }

    public boolean userHasBalanceRecords(Long userId) {
        String jpql = "select count(umbc) from UserMonthBalanceCredited umbc where umbc.userId = :userId";
        Long count = (Long) entityManager.createQuery(jpql)
                            .setParameter("userId", userId)
                            .getSingleResult();
        return count > 0;
    }

    public Object[] getTheUserBalance(Long userId) {
        String jpql = "select umbc.balance, ld.lookupDetDesc, ld1.lookupDetDesc, u.username " +
                      "from UserMonthBalanceCredited umbc " +
                      "left join LookupDet ld on ld.id = umbc.monthId " +
                      "left join LookupDet ld1 on ld1.id = umbc.yearId " +
                      "left join UserEntity u on u.userId = umbc.userId " +
                      "where u.userId = :userId";

        return (Object[]) entityManager.createQuery(jpql)
                          .setParameter("userId", userId)
                          .getSingleResult();
    }

}

