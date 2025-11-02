/*
  This script updates the last agreement and the message

  (c) 2013 Baader Computer, Roman Kunovsky
*/

update LSC_AGREEMENT
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'S';

update LSC_AGREEMENT
set ACTIVE = 1
where AGREEMENT_ID = 10;


update LSY_SYSTEM_MESSAGE
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'S';

update LSY_SYSTEM_MESSAGE
set ACTIVE = 1
where SYSTEM_MESSAGE_ID = 8;

commit;