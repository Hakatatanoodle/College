use collegedb

create table student
(
	crn int , 
	name varchar(15),
	age int , 
	marks float, 
	dob date
)

insert into student
values(1,'Yochan',20,50,'2008-06-22'),
		(2,'Shristi',20,50,'2008-06-22'),
		(3,'Sofiya',20,50,'2008-06-22'),
		(4,'killer',20,50,'2008-06-22'),
		(5,'ben',20,50,'2008-06-22')




select * from student

update student set age =21 where dob='2008-06-22'

truncate table student 

drop table student


alter table student 
	add address varchar(20)


