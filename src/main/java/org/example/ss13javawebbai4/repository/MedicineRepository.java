package org.example.ss13javawebbai4.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.ss13javawebbai4.entity.Medicine;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional(readOnly = true)
public class MedicineRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = entityManager.unwrap(Session.class);
        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        return session.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}

