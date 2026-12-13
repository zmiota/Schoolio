package pl.wsb.schoolio.grade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pl.wsb.schoolio.grade.entity.Grade;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudent_AlbumNumber(String albumNumber);

    List<Grade> findBySubject_Name(String name);

    List<Grade> findByStudent_ClassNameOrderByIssuedAtDesc(String className);

    @Query("""
            select s.name as subjectName, count(g) as gradesCount, avg(g.gradeValue) as averageGrade
            from Grade g join g.subject s
            group by s.name
            order by avg(g.gradeValue) desc
            """)
    List<SubjectGradeSummary> summarizeBySubject();
}
