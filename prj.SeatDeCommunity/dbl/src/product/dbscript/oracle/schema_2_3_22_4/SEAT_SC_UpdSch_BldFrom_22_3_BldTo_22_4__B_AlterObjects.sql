/*
  This script generates new database objects

  (c) 2012 Baader Computer, Roman Kunovsky
*/


ALTER TABLE "DSY_USER" add (
  "ACTIVE" Number(1,0) NULL
)
/

update DSY_USER
set ACTIVE = 1;
/

commit;
/

ALTER TABLE "DSY_USER" modify "ACTIVE" NOT NULL
/


ALTER TABLE "DSC_SALESMAN_PARTICIPATION" add (
  "ACTIVE" Number(1,0) NULL
)
/

update DSC_SALESMAN_PARTICIPATION
set ACTIVE = 1;
/

commit;
/

ALTER TABLE "DSC_SALESMAN_PARTICIPATION" modify "ACTIVE" NOT NULL
/

