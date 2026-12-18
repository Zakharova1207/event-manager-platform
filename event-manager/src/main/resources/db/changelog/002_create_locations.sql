drop table locations;
create table locations (
                          id bigserial primary key,
                          name varchar(255) not null,
                          address varchar(255) not null,
                          capacity integer CHECK (capacity >= 5),
                          description varchar(255)
);