/*
  Updates trophy definition

  (c) 2018 Baader Computer, Simon Kohout
*/

update DSC_TROPHY_CONDITION
set ALLOWED = 0
where TROPHY_CONDITION_ID in (605502, 605503, 605504, 605505, 605506);

commit;
