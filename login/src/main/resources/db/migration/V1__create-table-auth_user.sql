create table auth_user(
      id serial primary key,
      email varchar(100) unique not null,
      password varchar(100) not null,
      active boolean default true

);