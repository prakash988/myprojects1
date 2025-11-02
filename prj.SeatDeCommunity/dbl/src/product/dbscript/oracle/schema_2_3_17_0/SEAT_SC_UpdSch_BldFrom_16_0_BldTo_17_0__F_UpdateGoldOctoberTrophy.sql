/*
  This script updates the trophy "Goldener Oktober"

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY
set TROPHY_NAME = 'TROPHÄE GOLDENER OKTOBER'
where TROPHY_ID = 700;

commit;