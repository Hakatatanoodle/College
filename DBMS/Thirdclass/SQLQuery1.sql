--Arithmetic and logical - Lab 3 
/*
1. Display each student marks increased by 5 marks
2. Display each student marks after deducting 5 marks
3. Display double of each marks.
4. Display student who belongs to cse and scored more than 85 marks
5. Display student who are not in cse department
6. Display student details whose marks are between 70 and 90 

Display the list of student who belongs to computer department and starting with Y alphabet

like keyword - like 's%' - you can use this to select the students name whose letter begins from s 
*/
use yochankocollege

select * from student

--1
select stdname , Marks , Marks+5 as UpdatedMarks from student

--2
select stdname , Marks , Marks-5 as ReducedMarks from student

--3
select stdname, Marks , Marks*2 as DoubleMarks from student

--4
select * from student where department = 'computer' and marks > 85

--5 
select * from student where department != 'computer'

--6
select * from student 
	where marks not between 70 and 90

--6.5
select * from student 
	where marks between 70 and 90
	

--like keyword 
select * from student where stdname like 'y%'

select * from student where stdname like '%n'

select * from student where stdname like '_o%'

select * from student where department = 'computer' and stdname like  'y%'
