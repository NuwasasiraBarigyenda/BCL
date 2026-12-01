-- Portable between H2 (MySQL mode) and MySQL 8+.
CREATE TABLE admin_users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  must_change BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE company (
  id BIGINT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  tagline VARCHAR(200),
  established VARCHAR(60),
  address VARCHAR(250),
  po_box VARCHAR(100),
  phone1 VARCHAR(40),
  phone2 VARCHAR(40),
  email VARCHAR(150),
  website VARCHAR(150),
  about VARCHAR(2000),
  mission VARCHAR(2000)
);

CREATE TABLE credentials (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  label VARCHAR(120) NOT NULL,
  cred_value VARCHAR(150) NOT NULL,
  sort_order INT NOT NULL DEFAULT 0
);

CREATE TABLE team_members (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  role VARCHAR(120) NOT NULL,
  sort_order INT NOT NULL DEFAULT 0
);

CREATE TABLE services (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(120) NOT NULL,
  summary VARCHAR(300),
  details VARCHAR(2000),
  image VARCHAR(150),
  sort_order INT NOT NULL DEFAULT 0,
  published BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE projects (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  client VARCHAR(150),
  category VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  description VARCHAR(2000),
  image VARCHAR(150),
  sort_order INT NOT NULL DEFAULT 0,
  published BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE inquiries (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  kind VARCHAR(10) NOT NULL,
  name VARCHAR(120) NOT NULL,
  organisation VARCHAR(150),
  phone VARCHAR(40),
  email VARCHAR(150),
  service_name VARCHAR(120),
  location VARCHAR(150),
  timeline VARCHAR(120),
  subject VARCHAR(150),
  message VARCHAR(2000) NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'NEW',
  created_at DATETIME NOT NULL
);
