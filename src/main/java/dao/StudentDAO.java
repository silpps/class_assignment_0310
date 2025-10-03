package dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import model.Student;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

public class StudentDAO extends GenericDAO<Student> {
    public StudentDAO(EntityManager entityManager) {
        super(Student.class, entityManager);
    }

    public Student findStudentByRank(int rank) {
        return entityManager.createQuery("SELECT s FROM Student s WHERE s.rank = :rank", Student.class)
                .setParameter("rank", rank)
                .getSingleResult();
    }

    public List<Student> findJoinsFromSixMonths() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Student> cq = cb.createQuery(Student.class);
        Root<Student> root =cq.from(Student.class);
        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);
        cq.select(root).where(cb.greaterThanOrEqualTo(root.get("joinDate"), sixMonthsAgo));
        return entityManager.createQuery(cq).getResultList();
    }



}
