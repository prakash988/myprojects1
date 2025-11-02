/*
  Updates test scoring group data

  (c) 2027 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_scoring_group
set valid_until = '2024-12-31 23:59:59.999'
where scoring_group_id = 1;

commit;



