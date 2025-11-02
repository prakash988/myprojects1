/*
  Data conversion

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update LCU_CC_STRUCTURE 
set CC_STRUCTURE_NAME = 'I.', CC_STRUCTURE_CODE = 'STRUCTURE_1'
where CC_STRUCTURE_ID = 1000;

update LCU_CC_STRUCTURE 
set CC_STRUCTURE_NAME = 'II.', CC_STRUCTURE_CODE = 'STRUCTURE_2'
where CC_STRUCTURE_ID = 2000;

commit;
