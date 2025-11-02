/**
 * Inserts the default data
 
 * (c) 2019 Baader Computer, Roman Kunovsky
 */
 
 insert into DSY_USER (
   USER_ID,
   PORTAL_USER_ID,
   LOGIN_NAME,
   FIRST_NAME,
   LAST_NAME
 )
 values (
   1,
   99001,
   'BROWN',
   'Markus',
   'Brown'
 );
 
 insert into DSY_USER_ROLE (
   USER_ROLE_ID,
   USER_ID,
   USER_ROLE_DEF_ID
 )
 values (
   11,
   1,
   1
 );


commit;

