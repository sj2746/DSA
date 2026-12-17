CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
    declare off int;
    set off=N-1;
  RETURN (
      # Write your MySQL query statement below.
       select distinct salary 
       from employee 
       order by salary desc 
       limit off,1
  );
END