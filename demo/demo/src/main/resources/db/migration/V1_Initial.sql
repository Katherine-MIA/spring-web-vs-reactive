CREATE TABLE users(user_id INT NOT NULL,
                   name VARCHAR(45),
                   email VARCHAR(45),
                   PRIMARY KEY (user_id));

CREATE TABLE product(product_id INT NOT NULL,
                    name VARCHAR(45),
                    price DOUBLE,
                    description VARCHAR(200),
                    number_of_products INT,
                    characteristics JSON,
                    PRIMARY KEY (product_id));

CREATE TABLE comment(comment_id INT NOT NULL,
                    user_id INT NOT NULL,
                    product_id INT NOT NULL,
                    parent_comment_id INT,
                    comment VARCHAR(45),
                    PRIMARY KEY (comment_id),
                    FOREIGN KEY user_id REFERENCES users,
                    FOREIGN KEY product_id REFERENCES product
                    FOREIGN KEY parent_comment_id REFERENCES comment (id));

--CREATE TABLE comment(comment_id INT AUTO_INCREMENT,
--                    user_id INT,
--                    product_id INT,
--                    comment VARCHAR(200),
--                    PRIMARY KEY (comment_id, user_id, product_id)
--)

--CREATE TABLE product(comment_id INT AUTO_INCREMENT PRIMARY KEY,
--                    name VARCHAR(45),
--                    price DOUBLE,
--                    description VARCHAR(45),
--                    number_of_products INT,
--                    characteristics VARCHAR(23767) CONSTRAINT ensure_json CHECK (characteristics IS JSON));