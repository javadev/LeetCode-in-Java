# Write your MySQL query statement below
# #Easy #Database #SQL_I_Day_5_Union #2026_11_30_Time_364_ms_(89.70%)_Space_0.0_MB_(100.00%)
SELECT p.firstName , p.lastName , a.city , a.state
FROM Person p left join Address a
on p.personId = a.personId;
