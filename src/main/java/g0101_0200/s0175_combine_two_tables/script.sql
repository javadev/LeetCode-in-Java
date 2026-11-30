# Write your MySQL query statement below
# #Easy #Database #SQL_I_Day_5_Union #2026_11_30_Time_336_ms_(96.67%)_Space_0B_(100.00%)
SELECT p.firstName , p.lastName , a.city , a.state
FROM Person p left join Address a
on p.personId = a.personId;
