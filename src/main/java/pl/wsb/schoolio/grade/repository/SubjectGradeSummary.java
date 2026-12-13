package pl.wsb.schoolio.grade.repository;

public interface SubjectGradeSummary {
    String getSubjectName();

    long getGradesCount();

    Double getAverageGrade();
}
