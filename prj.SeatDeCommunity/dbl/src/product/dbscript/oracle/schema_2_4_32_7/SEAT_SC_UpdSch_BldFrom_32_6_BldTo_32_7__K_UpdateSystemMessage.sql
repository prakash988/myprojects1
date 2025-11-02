/*
  This script updates the system messages

  (c) 2017 Baader Computer, Roman Kunovsky
*/

update LSC_AGREEMENT
set SYSTEM_MESSAGE_ID = null
where AGREEMENT_ID = 17;

commit;
