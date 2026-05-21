create table users
(
    id         bigint auto_increment primary key,
    first_name varchar(50)                          not null,
    last_name  varchar(50)                          not null,
    email      varchar(50)                          not null unique,
    created_at datetime default (current_timestamp) null,
    password   varchar(255)                         not null
);

create table categories
(
    id   int auto_increment primary key,
    name varchar(50) not null
);

create table expenses
(
    id          bigint auto_increment primary key,
    title       varchar(250)                         not null,
    user_id     bigint                               not null,
    created_at  datetime default (current_timestamp) not null,
    updated_at  datetime default (current_timestamp) not null,
    category_id int                                  not null,
    constraint expenses_categories_id_fk
        foreign key (category_id) references categories (id),
    constraint expenses_users_id_fk
        foreign key (user_id) references users (id)
);