insert into users (id, name, date_of_birth, password) values
    (1, 'Ivan Petrov', date '1990-05-01', '{noop}password123'),
    (2, 'Anna Smirnova', date '1994-03-12', '{noop}password123'),
    (3, 'Petr Sokolov', date '1988-11-20', '{noop}password123');

insert into account (user_id, balance, initial_balance) values
    (1, 1000.00, 1000.00),
    (2, 500.00, 500.00),
    (3, 1500.00, 1500.00);

insert into email_data (user_id, email) values
    (1, 'ivan@example.com'),
    (2, 'anna@example.com'),
    (3, 'petr@example.com');

insert into phone_data (user_id, phone) values
    (1, '79207865432'),
    (2, '79207865433'),
    (3, '79207865434');

select setval('users_id_seq', (select max(id) from users));
