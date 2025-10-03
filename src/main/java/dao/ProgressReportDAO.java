package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.OptimisticLockException;
import model.Instructor;
import model.ProgressReport;
import model.Student;

import java.util.List;

public class ProgressReportDAO extends GenericDAO<Instructor> {
    public ProgressReportDAO(EntityManager entityManager) {
        super(Instructor.class, entityManager);
    }

    public List<Student> findStudentsWithRecentProgressReports() {
        return entityManager.createQuery("SELECT pr.student FROM ProgressReport pr WHERE pr.reportDate >= :threeMonthsAgo", Student.class)
                .setParameter("threeMonthsAgo", java.time.LocalDate.now().minusMonths(3))
                .getResultList();
    }

    public void update(ProgressReport entity) {
        EntityManager em = this.entityManager;
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (OptimisticLockException e) {
            System.out.println("Update failed! Another transaction modified the record.");
            em.getTransaction().rollback();
        }
    }

}
