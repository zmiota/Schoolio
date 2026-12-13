package pl.wsb.schoolio.subject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pl.wsb.schoolio.grade.entity.GradeCategory;
import pl.wsb.schoolio.subject.entity.Subject;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    Optional<Subject> findByName(String name);

    @Query("""
            select distinct s
            from Grade g join g.subject s
            where g.category = :category
            """)
    List<Subject> findDistinctByGradeCategory(@Param("category") GradeCategory category);
}
