# Write your MySQL query statement below
SELECT id,movie,description,rating
from Cinema
WHERE MOD(id,2)=1
and description!='boring'
ORDER BY rating DESC;