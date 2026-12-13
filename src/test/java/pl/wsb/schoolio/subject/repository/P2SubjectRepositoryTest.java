package pl.wsb.schoolio.subject.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.schoolio.grade.entity.GradeCategory;
import pl.wsb.schoolio.subject.entity.Subject;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
class P2SubjectRepositoryTest {

    @Autowired
    private SubjectRepository subjectRepository;

    @Test
    @Sql("/sql/lab04-grades.sql")
    @DisplayName("P2 Z których przedmiotów wystawiono co najmniej jedną ocenę podanej kategorii? Każdy przedmiot tylko raz")
    void p2SubjectsWithGradeCategory() {
        assertThat(subjectRepository.findDistinctByGradeCategory(GradeCategory.EXAM))
                .extracting(Subject::getName)
                .containsExactly("Matematyka");
    }
}
