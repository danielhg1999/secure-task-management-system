INSERT INTO roles (name, description)
    VALUES ('ROLE_ADMIN', 'User without any restrictions'),
('ROLE_USER', 'User with restrictions');

INSERT INTO users (first_name, last_name, email, password, id_rol)
VALUES ('Daniel', 'Gallardo', 'angeldanielh766@gmail.com', 'angelhg123', 1),
('Adrian', 'Hernandez', 'adrian@gmail.com', 'adrian123', 1),
('Jorge', 'Perez', 'jorge@gmail.com', 'jorge123', 2),
('Luis', 'Gutierrez', 'luis@gmail.com', 'luis123', 2);

INSERT INTO statuses (name)
VALUES ('PENDING'),('IN PROGRESS'), ('COMPLETED');

INSERT INTO tasks (title, description, created_at, due_date, id_status, id_user)
VALUES ('Requirements review', 'Analyze and document all the functionalities for the new method.',
        '2025-06-25 10:30:00', '2025-10-12 10:30:00', 1, 3),
        ('Implementing biometric validation', 'Develop and test the service.',
        '2025-06-25 09:00:00', '2025-11-16 10:30:00', 2, 4);