-- Database: student_profiles (Java DB), user: app, password: app
CREATE TABLE profiles (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    program VARCHAR(100),
    email VARCHAR(100),
    hobbies VARCHAR(200),
    intro VARCHAR(500)
);