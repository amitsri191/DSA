# Write your MySQL query statement below
select distinct a.num as 'ConsecutiveNums'
from logs a
	INNER JOIN logs b ON a.id=b.id-1
	INNER JOIN logs c ON b.id=c.id-1
WHERE a.num=b.num AND b.num=c.num;