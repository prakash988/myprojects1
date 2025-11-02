/*
  Inserts the default data

  (c) 2019 Baader Computer, Roman Kunovsky
*/

insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   1,
   'P2073R100',
   'Administrator'
 );
 
 insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   2,
   'P2073R110',
   'Alles Lesen'
 );

 insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   3,
   'P2073R230',
   'Vertriebsleitung'
 );

  insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   4,
   'P2073R200',
   'Verkaufsförderung'
 );

 insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   5,
   'P2073R220',
   'Großkunden'
 );

 insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   6,
   'P2073R210',
   'Disposition'
 );
 
 
 insert into LSY_USER_ROLE_DEF (
   USER_ROLE_DEF_ID,
   USER_ROLE_CODE,
   USER_ROLE_NAME
 )
 values (
   7,
   'P2073R300',
   'Controlling'
 );
 

commit;

