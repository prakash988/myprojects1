/*
  This script updates period short name

  (c) 2013 Baader Computer, Roman Kunovský
*/

update DSC_DEALER_EVALUATION_PERIOD set PERIOD_SHORT_NAME = 'Aug' where DEALER_EVALUATION_PERIOD_ID= 1408;

commit;