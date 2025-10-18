-- create table book(
--     id int auto_increment,
--     title varchar(255) NOT NULL ,
--     pages int not null ,
--     author varchar(255) not null
-- );
-- insert into book (title, pages, author) values ( 'Spring Boot : Up and Running', 328, 'Mark Heckler' );
create schema if not exists bikram;
set schema bikram;
create table if not exists book (
                     id int auto_increment,
                     title varchar(255) NOT NULL ,
                     pages int not null ,
                     author varchar(255) not null
);
-- Remove below line so that it won't insert the same data on every restart of the application.
insert into book (title, pages, author) values ( 'Spring Boot : Up and Running', 328, 'Mark Heckler' );