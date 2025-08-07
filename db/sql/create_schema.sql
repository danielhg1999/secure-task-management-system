--Table Rol
CREATE TABLE roles(
    id SERIAL PRIMARY KEY,
    name VARCHAR(15) NOT NULL,
    description VARCHAR NOT NULL
);

--Table Admins and Users
CREATE TABLE users(
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(30) NOT NULL,
    last_name VARCHAR(30) NOT NULL,
    email VARCHAR(70) NOT NULL,
    password VARCHAR(150) NOT NULL,
    id_rol INTEGER NOT NULL,
    CONSTRAINT fk_rol FOREIGN KEY (id_rol) REFERENCES roles(id)
);

--Table Statuses
CREATE TABLE statuses(
    id SERIAL PRIMARY KEY,
    name VARCHAR(15) NOT NULL
);

--Table Task
CREATE TABLE tasks(
    id SERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description VARCHAR(250) NOT NULL,
    created_at DATE NOT NULL,
    due_date DATE NOT NULL,
    end_date DATE,
    id_status INTEGER NOT NULL,
    id_user INTEGER NOT NULL,
    CONSTRAINT fk_status FOREIGN KEY (id_status) REFERENCES statuses(id),
    CONSTRAINT fk_user FOREIGN KEY (id_user) REFERENCES users(id)
);