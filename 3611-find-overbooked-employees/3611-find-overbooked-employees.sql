WITH weekly_meetings AS (
    SELECT 
        employee_id,
        YEARWEEK(meeting_date, 1) AS year_week,
        SUM(duration_hours) AS duration_total
    FROM meetings
    GROUP BY employee_id, YEARWEEK(meeting_date, 1)
    HAVING SUM(duration_hours) > 20
)
SELECT 
    w.employee_id,
    e.employee_name,
    e.department,
    COUNT(*) AS meeting_heavy_weeks
FROM weekly_meetings w
JOIN employees e 
    ON w.employee_id = e.employee_id
GROUP BY w.employee_id, e.employee_name, e.department
HAVING COUNT(*) >= 2
ORDER BY meeting_heavy_weeks DESC, e.employee_name ASC;
