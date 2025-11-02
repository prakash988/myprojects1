/*
  Updates "New agreement"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

update lsc_agreement set active = 0 where agreement_id = 12;

update lsc_agreement set active = 1 where agreement_id = 10;


commit;