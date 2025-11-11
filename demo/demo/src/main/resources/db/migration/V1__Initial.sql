CREATE TABLE users(user_id BIGINT NOT NULL AUTO_INCREMENT,
                   name VARCHAR(120),
                   email VARCHAR(200),
                   PRIMARY KEY (user_id));

CREATE TABLE product(product_id BIGINT NOT NULL AUTO_INCREMENT,
                    name VARCHAR(120),
                    price DOUBLE,
                    description VARCHAR(500),
                    number_of_products INT,
                    characteristics JSON,
                    PRIMARY KEY (product_id));

CREATE TABLE comment(comment_id BIGINT NOT NULL AUTO_INCREMENT,
                    user_id BIGINT NOT NULL,
                    product_id BIGINT NOT NULL,
                    parent_comment_id BIGINT,
                    comment VARCHAR(500),
                    PRIMARY KEY (comment_id),
                    FOREIGN KEY (user_id) REFERENCES users (user_id),
                    FOREIGN KEY (product_id) REFERENCES product (product_id),
                    FOREIGN KEY (parent_comment_id) REFERENCES comment (comment_id));