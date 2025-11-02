/*
  This script updates trophy definition for "SOMMER-SPRINT 2012"

  (c) 2012 Baader Computer, Roman Kunovsky
*/
update DSC_CAR_TROPHY 
set CAR_DIRECT_DELIVERY_REQUIRED = 1 
where TROPHY_ID >= 1000;


commit;
