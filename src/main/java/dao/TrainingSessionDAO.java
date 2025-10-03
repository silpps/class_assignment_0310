package dao;



import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import model.TrainingSession;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TrainingSessionDAO extends GenericDAO<TrainingSession> {
    public TrainingSessionDAO(EntityManager entityManager) {
        super(TrainingSession.class, entityManager);
    }

    public List<TrainingSession> findTrainingSessionsByStudentId(Long studentId) {
        return entityManager.createQuery(
                "SELECT ts FROM TrainingSession ts JOIN ts.students s WHERE s.id = :studentId", TrainingSession.class)
                .setParameter("studentId", studentId)
                .getResultList();
    }

    public List<TrainingSession> findTrainingSessionByLocation(String location) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<TrainingSession> cq = cb.createQuery(TrainingSession.class);
        Root<TrainingSession> root = cq.from(TrainingSession.class);
        cq.select(root).where(cb.equal(root.get("location"), location));
        return entityManager.createQuery(cq).getResultList();
    }



}
