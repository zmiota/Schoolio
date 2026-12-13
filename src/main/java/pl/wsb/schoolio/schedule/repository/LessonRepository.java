package pl.wsb.schoolio.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.wsb.schoolio.schedule.entity.Lesson;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
}