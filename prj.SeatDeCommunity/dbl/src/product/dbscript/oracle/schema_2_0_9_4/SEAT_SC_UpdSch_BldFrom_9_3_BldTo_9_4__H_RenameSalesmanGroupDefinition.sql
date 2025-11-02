/*
 Renamed salesman group name

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSC_SALESMAN_GROUP_DEF
set salesman_group_name = 'Verk‰ufer Einzelkunden'
where salesman_group_def_id = '10011';

update DSC_SALESMAN_GROUP_DEF
set salesman_group_name = 'Verk‰ufer Groﬂkunden'
where salesman_group_def_id = '10021';

update DSC_SALESMAN_GROUP_DEF
set salesman_group_name = 'Verk‰ufer Groﬂkunden'
where salesman_group_def_id = '20021';

update DSC_SALESMAN_GROUP_DEF
set salesman_group_name = 'Verk‰ufer Gebrauchtwagen'
where salesman_group_def_id = '30011';

commit;