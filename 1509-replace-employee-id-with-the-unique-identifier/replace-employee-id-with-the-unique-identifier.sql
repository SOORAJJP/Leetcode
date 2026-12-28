# Write your MySQL query statement below
select e.unique_id,em.name from employees em left join employeeuni e on em.id=e.id order by e.unique_id; 