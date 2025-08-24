CREATE TABLE IF NOT EXISTS cart (
    cart_id CHAR(4) NOT NULL PRIMARY KEY,
    client_id CHAR(8) NOT NULL
    );

CREATE TABLE IF NOT EXISTS item_cart (
    item_cart_id INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
    item_id CHAR(4) NOT NULL,
    cart_id CHAR(4) NOT NULL,
    quantity INT NOT NULL,
    CONSTRAINT fk_cart FOREIGN KEY (cart_id) REFERENCES cart(cart_id)
);
