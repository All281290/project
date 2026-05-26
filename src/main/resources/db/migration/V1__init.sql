create table users (
    id bigserial primary key,
    name varchar(500) not null,
    date_of_birth date not null,
    password varchar(500) not null check (char_length(password) between 8 and 500)
);

create table account (
    id bigserial primary key,
    user_id bigint not null unique references users(id),
    balance numeric(19, 2) not null check (balance >= 0),
    initial_balance numeric(19, 2) not null check (initial_balance >= 0)
);

create table email_data (
    id bigserial primary key,
    user_id bigint not null references users(id) on delete cascade,
    email varchar(200) not null unique
);

create table phone_data (
    id bigserial primary key,
    user_id bigint not null references users(id) on delete cascade,
    phone varchar(13) not null unique
);

create index idx_users_name on users(name);
create index idx_users_date_of_birth on users(date_of_birth);
create index idx_email_data_user_id on email_data(user_id);
create index idx_phone_data_user_id on phone_data(user_id);
