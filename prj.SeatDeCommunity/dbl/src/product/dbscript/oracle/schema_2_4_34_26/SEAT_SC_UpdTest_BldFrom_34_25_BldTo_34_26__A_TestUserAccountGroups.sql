/*
  Inserts new test users/account groups

  (c) 2019 Baader Computer, Simon Kohout
*/

/* User 1 */

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97001,
  97001,
  'SCHUR',
  'Bernhart ',
  'Schur',
  'schur@test.test',
  null,
  '42153',
  'A',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970011,
  97001,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97001,
  97001,
  'SCHUR',
  'Bernhart ',
  'Schur',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  970011,
  97001,
  'P2062R300'
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97001,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');

/* User 2 */

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97002,
  97002,
  'FLECK',
  'Jonas',
  'Fleck',
  'fleck@test.test',
  null,
  '42153',
  'W',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970021,
  97002,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97002,
  97002,
  'FLECK',
  'Jonas',
  'Fleck',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  970021,
  97002,
  'P2062R300'
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97002,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');

/* User 3 */

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97003,
  97003,
  'ROSSEL',
  'Timm',
  'Rossel',
  'rossel@test.test',
  null,
  '42153',
  'W',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970031,
  97003,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97003,
  97003,
  'ROSSEL',
  'Timm',
  'Rossel',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  970031,
  97003,
  'P2062R300'
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97003,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');
  
/* User 4 */  

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97004,
  97004,
  'MERTZ',
  'Ruprecht ',
  'Mertz',
  'mertz@test.test',
  null,
  '42153',
  'W',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970041,
  97004,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97004,
  97004,
  'MERTZ',
  'Ruprecht ',
  'Mertz',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  970041,
  97004,
  'P2062R300'
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97004,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');
  
  
/* User 5 */  

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97005,
  97005,
  'EULER',
  'Ansgar',
  'Euler',
  'euler@test.test',
  null,
  '42153',
  'W',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970051,
  97005,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97005,
  97005,
  'EULER',
  'Ansgar',
  'Euler',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97005,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');

/* User 6 */  

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SC_EMAIL,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  STATE,
  STATE_CHANGED_AT
)
values (
  97006,
  97006,
  'WEGNER',
  'Heine',
  'Wegner',
  'wegner@test.test',
  null,
  '42153',
  'W',
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  970061,
  97006,
  7
);

insert into TSY_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  SALUTATION_TYPE,
  DEALER_NUMBER,
  REGION_CODES,
  DISTRICT_CODES,
  SALESMAN_NUMBER,
  ACTIVE
)
values (
  97006,
  97006,
  'WEGNER',
  'Heine',
  'Wegner',
  'M',
  '42153',
  null,
  null,
  null,
  1
);

insert into TSY_USER_ROLE (
  USER_ROLE_ID,
  PORTAL_USER_ID,
  USER_ROLE_CODE
)
values (
  970061,
  97006,
  'P2062R300'
);

insert into DSY_SALESMAN(
  SALESMAN_ID,
  DEALER_ID,
  SALESMAN_TYPE,
  SALESMAN_STATUS)
values(
  97006,
  (select dealer_id from dsy_dealer where dealer_number = '42153'),
  'R',
  'G');  

/* Account group 1 */
  
insert into dsy_user_account_group(
  user_account_group_id,
  user_account_group_number,
  created_by,
  created_at)
values(
  1,
  '00001',
  500,
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  101,
  1,
  97001
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  102,
  1,
  97002
);

update dsy_user_account_group set master_ua_group_item_id=101, slave_ua_group_item_id=102 where user_account_group_id=1;

/* Account group 2 */

insert into dsy_user_account_group(
  user_account_group_id,
  user_account_group_number,
  created_by,
  created_at)
values(
  2,
  '00002',
  500,
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
); 

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  201,
  2,
  97003
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  202,
  2,
  97004
);

update dsy_user_account_group set master_ua_group_item_id=201, slave_ua_group_item_id=202 where user_account_group_id=2;

/* Account group 3 */

insert into dsy_user_account_group(
  user_account_group_id,
  user_account_group_number,
  created_by,
  created_at)
values(
  3,
  '00003',
  500,
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
); 

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  301,
  3,
  97001
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  302,
  3,
  97002
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  303,
  3,
  97003
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  304,
  3,
  97004
);

update dsy_user_account_group set parent_user_account_group_id=3 where user_account_group_id=1;
update dsy_user_account_group set parent_user_account_group_id=3 where user_account_group_id=2;
update dsy_user_account_group set master_ua_group_item_id=301, slave_ua_group_item_id=303 where user_account_group_id=3;

/* Account group 4 */

insert into dsy_user_account_group(
  user_account_group_id,
  user_account_group_number,
  created_by,
  created_at)
values(
  4,
  '00004',
  500,
  to_date('2019-12-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
); 

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  401,
  4,
  97005
);

insert into DSY_USER_ACCOUNT_GROUP_ITEM(
  user_account_group_item_id,
  user_account_group_id,
  user_id
)
values(
  402,
  4,
  97006
);

update dsy_user_account_group set master_ua_group_item_id=401, slave_ua_group_item_id=402 where user_account_group_id=4;

commit;