/*
  Copy user approvals

  (c) 2020 Baader Computer, Marketa Jarkovska
*/

delete from DSY_USER_ROLE where USER_ROLE_DEF_ID in 
(select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R230');

delete from DSY_USER_SESSION where USER_ROLE_DEF_ID in 
(select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R230');

delete from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R230';

delete from DSY_USER_ROLE where USER_ROLE_DEF_ID in 
(select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R340');

delete
from DSY_USER_SESSION
where USER_ROLE_DEF_ID in
      (select USER_ROLE_DEF_ID from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R340');

delete
from LSY_USER_ROLE_DEF
where USER_ROLE_CODE = 'P2062R340';

insert into LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID,
                               USER_ROLE_CODE,
                               USER_ROLE_NAME)
values (17, 'P2062R241', 'AFTER SALES COMMUNITY STAFF');

insert into LSY_USER_ROLE_DEF (USER_ROLE_DEF_ID,
                               USER_ROLE_CODE,
                               USER_ROLE_NAME)
values (18, 'P2062R421', 'SPARE PARTS');

commit;