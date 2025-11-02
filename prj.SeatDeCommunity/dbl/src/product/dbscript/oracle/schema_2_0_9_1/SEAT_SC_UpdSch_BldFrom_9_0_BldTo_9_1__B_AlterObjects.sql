/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSC_SALESMAN_GROUP_DEF" add (
  "TOP_SALESMEN_COUNT" Number(2,0)
)
/

/* Update salesman group definitions */

update DSC_SALESMAN_GROUP_DEF
set TOP_SALESMEN_COUNT = 3;

update DSC_SALESMAN_GROUP_DEF
set TOP_SALESMEN_COUNT = 10
where SALESMAN_GROUP_DEF_ID = 10011;

update DSC_SALESMAN_GROUP_DEF
set TOP_SALESMEN_COUNT = 2
where SALESMAN_GROUP_DEF_ID = 10021;

commit;


ALTER TABLE "DSC_SALESMAN_GROUP_DEF" modify (
  "TOP_SALESMEN_COUNT" Number(2,0) NOT NULL
)
/
