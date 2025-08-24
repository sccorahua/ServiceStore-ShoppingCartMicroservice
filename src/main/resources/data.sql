INSERT INTO cart
    (cart_id, client_id)
VALUES
    ('CA01','74434572'),
    ('CA02','65434572'),
    ('CA03','11434572'),
    ('CA04','99434572');

INSERT INTO item_cart
    (cart_id ,item_id, quantity)
VALUES
    ('CA01', 'PR01', 1),
    ('CA01', 'PR03', 3),
    ('CA01', 'PR05', 1),
    ('CA02', 'PR01', 1),
    ('CA02', 'PR02', 3),
    ('CA03', 'PR05', 1),
    ('CA04', 'PR01', 1),
    ('CA04', 'PR03', 3),
    ('CA04', 'PR05', 1);