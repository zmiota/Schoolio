insert into subject (id, name, short_code, mandatory) values
    (1, 'Matematyka', 'MAT', true),
    (2, 'Język polski', 'POL', true),
    (3, 'Informatyka', 'INF', false);

insert into student (id, album_number, class_name, birth_date) values
    (1, '113667', '4A', '2004-05-12'),
    (2, '113500', '4A', '2004-08-21'),
    (3, '113577', '4B', '2004-11-03');

insert into grade (grade_value, weight, category, issued_at, student_id, subject_id) values
    (5, 3, 'EXAM', '2026-11-02', 1, 1),
    (4, 2, 'QUIZ', '2026-11-05', 2, 1),
    (5, 1, 'HOMEWORK', '2026-11-10', 3, 3);
