create database studentdb;
use studentdb;

create table student (
	id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    course varchar(100),
    country varchar(100)
);