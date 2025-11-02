/*
  Update trophy definitions

  (c) 2013 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY
set TROPHY_NAME = 'STEIGERUNG &#34GEWERTETE VERKÄUFE&#34'
where TROPHY_ID = 2900;


update DSC_TROPHY_STEP
set 
TROPHY_STEP_NAME = replace(TROPHY_STEP_NAME, ' IN ', ' IM '),
TROPHY_STEP_NAME_FORMATTED = replace(TROPHY_STEP_NAME_FORMATTED, '<br>IN ', '<br>IM ')
where (TROPHY_ID >= 2100) and (TROPHY_ID <> 2900);


commit;