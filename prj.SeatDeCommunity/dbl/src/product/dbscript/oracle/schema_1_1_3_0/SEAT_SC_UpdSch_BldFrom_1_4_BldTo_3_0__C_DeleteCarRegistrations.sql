/*
This script generates new database objects

(c) 2009 Baader Computer, Roman Kunovsky
*/

delete from DSC_CAR_REGISTRATION;
delete from DSC_LOTTERY_WINNER;

update DSC_USER
set IS_REGISTERED = 0;

commit;

