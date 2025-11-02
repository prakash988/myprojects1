/*
  This script updates the dealer competition "DAUERLAUF 2013"

  (c) 2013 Baader Computer, Roman Kunovský
*/


update DSC_COMPETITION
set COMPETITION_NAME = 'DAUERLAUF 2013', COMPETITION_SHORT_NAME = 'DAUERLAUF 2013'
where COMPETITION_ID = 14;


/* Dealer evaluation groups */

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSI (Gesamt zufridenheit)'
where DEALER_EVALUATION_GROUP_ID = 1401;


update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'Vorstellung KD-Berater'
where DEALER_EVALUATION_GROUP_ID = 1402;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'Aktives Probefahrtangebot'
where DEALER_EVALUATION_GROUP_ID = 1403;



/* Dealer group definitions */

update DSC_DEALER_GROUP_DEF 
set TOP_DEALER_COUNT = 10, TOP_DEALER_MIN_POINTS = 0
where COMPETITION_ID = 14;


commit;