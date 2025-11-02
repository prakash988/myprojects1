/*
  This script updates matches of the "WM-TIPPSPIEL 2014"

  (c) 2014 Baader Computer, Jiri Pergl
*/


update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-13 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 108;
 
update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-14 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 120;
 
update DTC_MATCH set 
  PLAYER_1_ID = 120,
   PLAYER_2_ID = 119
where MATCH_ID = 126;
 
update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 131;
 
update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 138;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 144;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-18 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 104;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 116;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-14 03:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 114;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 128;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-21 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 134;

update DTC_MATCH set 
   MATCH_DATE = to_date('2014-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where MATCH_ID = 140;

update DTC_MATCH set 
  PLAYER_1_ID = 104,
  PLAYER_2_ID = 101
where MATCH_ID = 105;

update DTC_MATCH_GROUP set 
  MATCH_GROUP_NAME = 'Spiel um Platz 3'
where MATCH_GROUP_ID = 112;

commit;