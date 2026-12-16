# Write your MySQL query statement below
SELECT max(num) as num
FROM(
select num 
from MyNumbers
group by num
having COUNT(num )=1
order by num DESC
limit 1
) AS single_number;