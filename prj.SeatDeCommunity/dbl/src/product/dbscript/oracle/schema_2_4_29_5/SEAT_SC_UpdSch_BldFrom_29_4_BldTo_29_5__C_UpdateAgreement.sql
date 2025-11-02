/*
  Updates agreement

  (c) 2014 Baader Computer, Jiri Pergl
*/

update lsc_agreement
set active = 0 
where competition_group_type = 'S';

update lsc_agreement
set active = 1, system_message_id = 8
where agreement_id = 12;
commit;