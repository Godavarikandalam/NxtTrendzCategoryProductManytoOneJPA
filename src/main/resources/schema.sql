create TABLE IF NOT EXISTS category(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(250),
    description	VARCHAR(500)
);

create TABLE IF NOT EXISTS product(
    id	INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(250),
    description	VARCHAR(500),
    price DOUBLE,
    categoryId INT,
    FOREIGN KEY(categoryId) REFERENCES category(id)
);
