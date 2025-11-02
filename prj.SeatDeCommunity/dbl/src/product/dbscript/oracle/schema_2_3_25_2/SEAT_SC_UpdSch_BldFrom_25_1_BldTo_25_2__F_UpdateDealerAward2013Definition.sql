/*
  This script updates the dealer award competition

  (c) 2013 Baader Computer, Roman Kunovský
*/


update DSC_DEALER_GROUP_DEF
set DEALER_GROUP_NAME = 'Wertungsgruppe 1: 0-89 AK', 
    DEALER_GROUP_SHORT_NAME = 'Gruppe 1'
where DEALER_GROUP_DEF_ID = 1401;

update DSC_DEALER_GROUP_DEF
set DEALER_GROUP_NAME = 'Wertungsgruppe 2: 90-149 AK', 
    DEALER_GROUP_SHORT_NAME = 'Gruppe 2'
where DEALER_GROUP_DEF_ID = 1402;

update DSC_DEALER_GROUP_DEF
set DEALER_GROUP_NAME = 'Wertungsgruppe 3: 150-249 AK', 
    DEALER_GROUP_SHORT_NAME = 'Gruppe 3'
where DEALER_GROUP_DEF_ID = 1403;

update DSC_DEALER_GROUP_DEF
set DEALER_GROUP_NAME = 'Wertungsgruppe 4: ab 250 AK', 
    DEALER_GROUP_SHORT_NAME = 'Gruppe 4'
where DEALER_GROUP_DEF_ID = 1404;


commit;