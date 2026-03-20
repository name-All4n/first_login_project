create table user_profile (
  id serial primary key,
  auth_user_id int unique,
  name varchar(100) not null,
  cpf varchar (11) not null,
  gender varchar (20) not null,
  foreign key (auth_user_id) references auth_user(id)
);