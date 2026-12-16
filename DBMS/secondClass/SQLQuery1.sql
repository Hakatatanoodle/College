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


/*Aggregat functions
	-count
	-avg
	-mean
	-max
	-min
*/

--Count()
select count(*)  from student
select department, count(*) as No_of_student from student /* 'as' is an alias which is used to give heading to the column*/
	 where department = 'computer' group by department

--count the number of student in each semester 
select semester , count(*) as No_of_student from student
	group by semester 


/*
Questions 
1.find the total marks obtained by all the students
2.find the total fee collected from all student 
3.find the total marks obtained by CSE
4.find the total marks obtained by student in each department
5.find the average marks of all student
6.find the highest marks obtained by any student
7.find the lowest marks obtained by any student
8.find the minimum fee paid by any student
9.display the total no of student , total marks , average marks , highest and lowest marks in a single query

*/

--qn1 

select sum(marks) as total_marks from student

--q2 

select sum(fee) as total_fee from student

--q3

select department ,sum(marks) as total_marks from student	
	where department = 'computer' group by department
	
---q4

select department ,sum(marks) as total_marks from student	
	 group by department

--q5

select avg(marks) as avg_marks from student

--q6

select max(marks) as highest_marks from student

--q7

select min(marks) as lowest_marks from student

--q8

select min(fee) as min_fee from student

--q9

select 
	count(*) as no_of_student ,
	sum(marks) as total_marks ,
	avg(marks) as avg_marks ,
	max(marks) as highest_marks,
	min(marks) as lowest_marks
	from student