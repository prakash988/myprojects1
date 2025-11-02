/*
  This script updates the dealer award competition

  (c) 2013 Baader Computer, Roman Kunovský
*/


/* Dealer evaluation groups */

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSI: Gesamtzufriedenheit'
where DEALER_EVALUATION_GROUP_ID in (1401, 1501);


update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'SSI: Vorstellung Kundendienst-Berater'
where DEALER_EVALUATION_GROUP_ID in (1402, 1502);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'SSI: Aktives Probefahrtangebot'
where DEALER_EVALUATION_GROUP_ID in (1403, 1503);


commit;