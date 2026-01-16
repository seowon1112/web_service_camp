-- 데이터베이스 생성 (필요한 경우)
-- CREATE DATABASE IF NOT EXISTS school;
-- USE school;

-- user 테이블 생성
CREATE TABLE IF NOT EXISTS user (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- student 테이블 생성
CREATE TABLE IF NOT EXISTS student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 기본 사용자 추가 (테스트용)
INSERT INTO user (username, password) VALUES ('admin', '1234');
INSERT INTO user (username, password) VALUES ('user', 'pass');

