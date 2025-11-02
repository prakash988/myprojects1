/*
  Updates trophy definition

  (c) 2019 Baader Computer, Simon Kohout
*/

update dsc_trophy_step set 
  trophy_award_description='Verkäuferprovision zählt einmalig bei Erreichen der Trophäe',
  bonus_award_description='je 100 Euro Verkäuferprovision'
  where trophy_step_id in (6101,6111);
commit;  
