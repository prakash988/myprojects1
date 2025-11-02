/*
  Updates summer competitions 2015

  (c) 2014 Baader Computer, Roman Kunovsky
*/

update dsc_competition 
set competition_name = 'SEAT BEST-SELLER',
    competition_short_name = 'SEAT BEST-SELLER'
where competition_id = 26;

update dsc_competition 
set competition_name = 'UPGRADE WOCHEN',
    competition_short_name = 'UPGRADE WOCHEN',
    evaluation_start_date = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), 
    display_start_date = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 27;

update dsc_competition 
set competition_name = 'ENJOY2CONNECT',
    competition_short_name = 'ENJOY2CONNECT',
    evaluation_start_date = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), 
    display_start_date = to_date('2015-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where competition_id = 28;

update dsc_competition 
set competition_name = 'BEST-SELLER JULI (IBIZA)',
    competition_short_name = 'BEST-SELLER JULI (IBIZA)'
where competition_id = 30;



update dsc_competition_shortcut 
set competition_shortcut_name = 'SEAT BEST-SELLER'
where competition_id = 26;

update dsc_competition_shortcut 
set competition_shortcut_name = 'UPGRADE WOCHEN'
where competition_id = 27;

update dsc_competition_shortcut 
set competition_shortcut_name = 'ENJOY2CONNECT'
where competition_id = 28;


commit;