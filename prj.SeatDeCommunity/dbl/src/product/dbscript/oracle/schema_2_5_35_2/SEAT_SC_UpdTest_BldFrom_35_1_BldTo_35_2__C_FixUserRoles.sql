/*
  Fix user roles in test dbs

  (c) 2020 Baader Computer, Simon Kohout
*/

update LSY_USER_ROLE_DEF
set USER_ROLE_CODE='temp1'
where USER_ROLE_DEF_ID = 17;
update LSY_USER_ROLE_DEF
set USER_ROLE_CODE='temp2'
where USER_ROLE_DEF_ID = 18;

update LSY_USER_ROLE_DEF
set USER_ROLE_CODE='P2062R241'
where USER_ROLE_DEF_ID = 17;
update LSY_USER_ROLE_DEF
set USER_ROLE_CODE='P2062R421'
where USER_ROLE_DEF_ID = 18;

insert into LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID,USER_ROLE_CODE,USER_ROLE_NAME)
values (13,'P2062R240','SERVICE_PROVIDER');
insert into DSY_USER_ROLE (USER_ROLE_ID,USER_ID,USER_ROLE_DEF_ID)
values (99003,99003,13);

update TSY_USER_ROLE set user_role_code='P2062R421' where user_role_code='P2062R241';
update TSY_USER_ROLE set user_role_code='P2062R241' where user_role_code='P2062R240';
insert into TSY_USER_ROLE (USER_ROLE_ID, PORTAL_USER_ID,USER_ROLE_CODE)
values (990031,99003,'P2062R240');

commit;