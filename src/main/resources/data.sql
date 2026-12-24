ALTER TABLE patient
ALTER COLUMN create_date SET DEFAULT CURRENT_TIMESTAMP;

INSERT INTO patient
(name, birth_date, gender, email, age, blood_group)
VALUES
('Trilok', '2000-05-15 10:30:00', 'Male', 'trdilgmail.com', 26, 'A_POSITIVE'),
('Ravis', '2000-05-15 10:30:00', 'Male', 'sagar@gmail.com', 23, 'A_NEGATIVE');