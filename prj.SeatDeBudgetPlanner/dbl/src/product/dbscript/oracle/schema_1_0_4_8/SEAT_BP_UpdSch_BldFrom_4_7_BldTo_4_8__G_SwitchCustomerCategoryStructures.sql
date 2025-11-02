/*
  Modification of customer category structure II.

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE
set ACTIVE = 0
where CC_STRUCTURE_ID = 1000;

update LCU_CC_STRUCTURE
set ACTIVE = 1
where CC_STRUCTURE_ID = 2000;

commit;