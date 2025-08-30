package com.append.expense_tracker.utils.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class UtilRepository {
    @PersistenceContext
    private EntityManager entityManager;
    public List<Object[]> getLookUpList(String lookupCode) {

        String jpql = "SELECT ld.id , ld.lookupDetDesc, ld.lookupDetCode " +
                "FROM LookupDet ld " +
                "LEFT JOIN ld.lookup l " +
                "WHERE l.lookupCode = :lookupCode";


        return entityManager.createQuery(jpql, Object[].class)
                .setParameter("lookupCode", lookupCode)  // use method parameter here, not hardcoded "YER"
                .getResultList();
    }

}
