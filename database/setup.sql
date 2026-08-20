CREATE DATABASE IF NOT EXISTS labcare_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

-- Recommended dedicated local user. Change the password before running.
CREATE USER IF NOT EXISTS 'labcare_user'@'localhost' IDENTIFIED BY 'replace_with_your_strong_password';
GRANT ALL PRIVILEGES ON labcare_db.* TO 'labcare_user'@'localhost';
FLUSH PRIVILEGES;
