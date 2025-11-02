/*
  This script updates the basis data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'Teile und Zubehör: After Sales Steigerung zum Vorjahr'
where DEALER_EVALUATION_GROUP_ID = 407;


commit;
