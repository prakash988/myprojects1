/*
  Inserts the user agreement for the job user

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into DSC_USER_AGREEMENT (
  USER_AGREEMENT_ID,
  USER_ID,
  AGREEMENT_ID,
  AGREEMENT_DATE
)
select 
  S_DSC_USER_AGREEMENT.nextval,
  user_id,
  19,
  to_date('2018-10-03 11:00:00', 'yyyy-mm-dd hh24:mi:ss')
from dsy_user  
where login_name = 'SYSTEM_JOB';

commit;