# Write your MySQL query statement below
SELECT coalesce(
(select num 
from MyNumbers
group by num
having COUNT(num )=1
order by num DESC
limit 1),null
) AS num;