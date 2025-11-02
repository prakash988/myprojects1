/*
  Update trophy definitions

  (c) 2013 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_STEP
set TROPHY_STEP_NAME_FORMATTED = replace(TROPHY_STEP_NAME, ' VERKAUFT ', '<br>VERKAUFT<br>')
where (TROPHY_ID >= 2100) and (TROPHY_ID <> 2900);


commit;