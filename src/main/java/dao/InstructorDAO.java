package dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import model.Instructor;
import jakarta.persistence.EntityManager;

import java.util.List;

public class InstructorDAO extends GenericDAO<Instructor> {
    public InstructorDAO(EntityManager entityManager) {
        super(Instructor.class, entityManager);
    }

    public Instructor findInstructorBySpecialization(String specialization) {
        return entityManager.createQuery("SELECT i FROM Instructor i WHERE i.specialization = :specialization", Instructor.class)
                .setParameter("specialization", specialization)
                .getSingleResult();
    }

    public List<Instructor> findInstructorWithMoreThan5YearsExperience(){
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Instructor> cq = cb.createQuery(Instructor.class);
        Root<Instructor> root = cq.from(Instructor.class);
        cq.select(root).where(cb.greaterThan(root.get("experienceYears"), 5));
        return entityManager.createQuery(cq).getResultList();
    }


}
