# Write your MySQL query statement below
#SELECT player_id, event_date as first_login FROM Activity GROUP BY player_id ORDER BY event_date DESC;

#Select a.player_id, a.event_date as first_login From Activity a LEFT JOIN Activity c ON a.player_id=c.player_id and a.event_date<c.event_date GROUP BY a.player_id;

SELECT player_id, MIN(event_date) AS first_login FROM Activity GROUP BY player_id;
