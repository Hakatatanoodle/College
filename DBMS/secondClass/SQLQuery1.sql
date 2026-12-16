create database yochankocollege

use yochankocollege

create table student
(
	stdId int primary key identity,
	stdname varchar(50) ,
	Department varchar(50),
	Semester int ,
	Marks decimal(5,2),
	Fee decimal(10,2)
);

select * from student


insert into student (stdname ,department , semester , marks , fee)
	values('Yochan','Computer',3,100.00,10000.00),
	('Mochan','Computer',3,100,10000),
	('Bochan','Computer',3,100,10000),
	('Lochan','Electrical',3,50,10000),
	('Kochan','Electrical',3,50,10000),
	('Chochan','Electrical',3,50,10000),
	('Nochan','Civil',3,40,10000),
	('Yeschan','Civil',3,40,10000),
	('Gochan','Civil',3,40,10000),
	('Hoechan','Architecture',3,40,0.0)