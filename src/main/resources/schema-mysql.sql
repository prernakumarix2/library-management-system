CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS books (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  author VARCHAR(255) NOT NULL,
  isbn VARCHAR(32) UNIQUE,
  category VARCHAR(100),
  total_copies INT NOT NULL,
  available_copies INT NOT NULL,
  CONSTRAINT chk_book_copies CHECK (
    total_copies >= 0 AND available_copies >= 0
    AND available_copies <= total_copies
  )
);

CREATE TABLE IF NOT EXISTS members (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  phone VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS loans (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  book_id BIGINT NOT NULL,
  member_id BIGINT NOT NULL,
  issue_date DATE NOT NULL,
  due_date DATE NOT NULL,
  return_date DATE,
  CONSTRAINT fk_loan_book FOREIGN KEY (book_id) REFERENCES books(id),
  CONSTRAINT fk_loan_member FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE INDEX idx_loans_member ON loans(member_id);
CREATE INDEX idx_loans_active ON loans(return_date);
