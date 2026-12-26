# Write your MySQL query statement below
SELECT d.name as Department,e.name as employee,e.salary
from Employee e  
INNER JOIN department d  
	ON e.`departmentId`=d.id
WHERE e.salary=(
	SELECT MAX(e2.salary)
	FROM Employee e2
	where `departmentId`=e.`departmentId`
	);