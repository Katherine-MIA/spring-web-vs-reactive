CREATE TABLE category(
    category_id BIGINT NOT NULL AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    type VARCHAR(20),
    PRIMARY KEY (category_id),
    FOREIGN KEY (product_id) REFERENCES product (product_id)
);

CREATE TABLE seller(
    seller_id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(120),
    location VARCHAR(250),
    email VARCHAR(200),
    PRIMARY KEY (seller_id)
);

CREATE TABLE product_price(
    product_price_id BIGINT NOT NULL AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    seller_id BIGINT NOT NULL,
    price DOUBLE,
    PRIMARY KEY (product_price_id),
    FOREIGN KEY (product_id) REFERENCES product (product_id),
    FOREIGN KEY (seller_id) REFERENCES seller (seller_id)
);

