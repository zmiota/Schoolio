package pl.wsb.schoolio.grade.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.schoolio.grade.entity.Grade;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = "spring.sql.init.mode=never")
class P1GradeRepositoryTest {

    @Autowired
    private GradeRepository gradeRepository;

    @Test
    @Sql("/sql/lab04-grades.sql")
    @DisplayName("P1 Jakie oceny otrzymali uczniowie z podanej klasy? Od najnowszej daty wystawienia")
    void p1GradesByStudentClassOrderByIssuedAtDesc() {
        assertThat(gradeRepository.findByStudent_ClassNameOrderByIssuedAtDesc("4A"))
                .extracting(Grade::getIssuedAt)
                .containsExactly(LocalDate.of(2026, 11, 5), LocalDate.of(2026, 11, 2));
    }
}
