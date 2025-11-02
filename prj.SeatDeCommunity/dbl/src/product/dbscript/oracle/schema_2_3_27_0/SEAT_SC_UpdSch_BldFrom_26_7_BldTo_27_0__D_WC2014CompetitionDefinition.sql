/*
  This script creates new tip competition "WM-TIPPSPIEL 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

insert into DTC_WINNER (
  WINNER_ID,
  TIP_GAME_ID,
  PLAYER_ID,
  TIP_START_DATE,
  TIP_END_DATE
)
values (
  1,
  1,
  null,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-12 18:00:00', 'yyyy-mm-dd hh24:mi:ss')
);


commit;