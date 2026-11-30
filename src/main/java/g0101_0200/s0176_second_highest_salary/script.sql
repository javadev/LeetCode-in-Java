# Write your MySQL query statement below
# #Easy #Database #SQL_I_Day_5_Union #2026_11_30_Time_336_ms_(96.67%)_Space_0B_(100.00%)
SELECT
    IFNULL(
        (
            SELECT DISTINCT Salary
            FROM Employee
            ORDER BY Salary DESC
            LIMIT 1 OFFSET 1
        ),
        NULL
    ) AS SecondHighestSalary;
