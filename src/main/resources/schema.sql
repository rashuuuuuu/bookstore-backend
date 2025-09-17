CREATE TABLE book (
                      id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      book_code VARCHAR(255) NOT NULL,
                      description TEXT NOT NULL,
                      icon VARCHAR(255) NOT NULL,
                      price DOUBLE NOT NULL,
                      author VARCHAR(255) NOT NULL,
                      publisher VARCHAR(255) NOT NULL,
                      category VARCHAR(255) NOT NULL,
                      status VARCHAR(255) NOT NULL
);