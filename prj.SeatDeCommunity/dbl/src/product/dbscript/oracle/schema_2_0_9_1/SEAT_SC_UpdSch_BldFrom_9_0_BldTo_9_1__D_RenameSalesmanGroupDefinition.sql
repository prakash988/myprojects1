/*
 Renamed salesman group name

  (c) 2011 Baader Computer, Jiri Pergl
*/

update dsc_salesman_group_def
set salesman_group_name = 'Einzelkundenverkäufer'
WHERE salesman_group_def_id = '10011';

commit;