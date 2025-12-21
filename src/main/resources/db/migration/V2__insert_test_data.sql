INSERT INTO t_permission (name) VALUES
('USER'),
('ADMIN');


INSERT INTO users (username, email, password) VALUES
('test', 'testtest.com', '$2a$10$dummyhashedpassword1'),
('admin', 'admin@test.com', '$2a$10$dummyhashedpassword2');


INSERT INTO user_permissions (user_id, permission_id) VALUES
(1, 1),
(2, 2);

INSERT INTO books (title, name, author, genre, year, price, image_url) VALUES
('Clean Code', 'Clean Code', 'Robert C. Martin', 'Programming', 2008, 5500,
 'https://example.com/clean-code.jpg'),

('Effective Java', 'Effective Java', 'Joshua Bloch', 'Programming', 2018, 6200,
 'https://example.com/effective-java.jpg'),

('Spring in Action', 'Spring in Action', 'Craig Walls', 'Programming', 2021, 7000,
 'https://example.com/spring-in-action.jpg'),

('1984', '1984', 'George Orwell', 'Fiction', 1949, 3000,
 'https://example.com/1984.jpg');


INSERT INTO cart (user_id) VALUES
(1);


INSERT INTO cart_item (cart_id, book_id, quantity) VALUES
(1, 1, 1),
(1, 4, 2);


INSERT INTO orders (user_id, total_price, status, created_at) VALUES
(1, 11500, 'NEW', NOW());


INSERT INTO order_item (order_id, book_id, quantity, price) VALUES
(1, 1, 1, 5500),
(1, 4, 2, 3000);


INSERT INTO payment (order_id, amount, status, payment_date) VALUES
(1, 11500, 'PAID', NOW());
