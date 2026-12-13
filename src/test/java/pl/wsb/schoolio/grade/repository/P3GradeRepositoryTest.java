package pl.wsb.schoolio.grade.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest(properties = "spring.sql.init.mode=never")
class P3GradeRepositoryTest {

    @Autowired
    private GradeRepository gradeRepository;

    @Test
    @Sql("/sql/lab04-grades.sql")
    @DisplayName("P3 Jak wypadają poszczególne przedmioty? Nazwa, liczba ocen i średnia, od najwyższej średniej")
    void p3SubjectGradesSummary() {
        assertThat(gradeRepository.summarizeBySubject())
                .extracting(SubjectGradeSummary::getSubjectName, SubjectGradeSummary::getGradesCount,
                        SubjectGradeSummary::getAverageGrade)
                .containsExactly(tuple("Informatyka", 1L, 5.0), tuple("Matematyka", 2L, 4.5));
    }
}
