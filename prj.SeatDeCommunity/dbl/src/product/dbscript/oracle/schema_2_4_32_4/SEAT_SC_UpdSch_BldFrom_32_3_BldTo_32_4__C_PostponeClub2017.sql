/*
  This script postopenes competition "CLUB 2017"

  (c) 2016 Baader Computer, Simon Kohout
*/

UPDATE DSC_COMPETITION SET 
  DISPLAY_START_DATE=to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  EVALUATION_START_DATE=to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
WHERE COMPETITION_ID=48;


update lsy_system_message 
set active = 0
where competition_group_type = 'S';

update lsy_system_message 
set active = 1
where system_message_id = 12;

update lsc_agreement set active = 1 where agreement_id = 15;
update lsc_agreement set active = 0 where agreement_id = 17;


commit;
