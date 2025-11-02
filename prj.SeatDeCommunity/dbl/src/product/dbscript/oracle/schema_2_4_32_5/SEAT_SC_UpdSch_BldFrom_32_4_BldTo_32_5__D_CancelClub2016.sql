/*
  This script cancel competition "CLUB 2016"

  (c) 2016 Baader Computer, Simon Kohout
*/

UPDATE DSC_COMPETITION SET 
  DISPLAY_END_DATE=to_date('2017-01-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
WHERE COMPETITION_ID=39;

commit;
