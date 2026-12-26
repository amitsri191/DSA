# Write your MySQL query statement below
WITH RankedSalaries AS(
	SELECT
		d.name as Department,
		e.name AS Employee,
		e.salary as Salary,
		RANK() OVER(PARTITION BY e.`departmentId` ORDER BY e.salary DESC) as rnk
		FROM Employee e 
		JOIN department d
			ON e.`departmentId`=d.id
)
SELECT Department,Employee,salary
FROM RankedSalaries
WHERE rnk=1;