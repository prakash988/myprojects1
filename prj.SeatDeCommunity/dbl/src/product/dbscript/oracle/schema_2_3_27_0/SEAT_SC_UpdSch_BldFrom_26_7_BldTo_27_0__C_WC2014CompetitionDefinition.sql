/*
  This script creates new tip competition "WM-TIPPSPIEL 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 3 and 100;


/* Insert new competition "WM-TIPPSPIEL 2014" */

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_SHORT_NAME,
  COMPETITION_CODE,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_START_DATE,
  EVALUATION_END_DATE,
  SORT_ORDER
)
values (
  21,
  'WM-TIPPSPIEL 2014',
  'WM-TIPPSPIEL 2014',
  'WM2014',
  'T',
  to_date('2014-05-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-05-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-07-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  3
);

insert into DTC_TIP_COMPETITION (
  COMPETITION_ID
)
values (
  21
);

insert into DTC_TIP_GAME (
  TIP_GAME_ID
)
values (
  1
);


insert into DTC_TIP_EVALUATION_GROUP (
  TIP_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  TIP_EVALUATION_CODE,
  TIP_GAME_ID
)
values (
  21001,
  21,
  'WC2014_U',
  1
);

insert into DTC_USER_GROUP_DEF (
  USER_GROUP_DEF_ID,
  TIP_EVALUATION_GROUP_ID,
  USER_GROUP_CODE,
  USER_GROUP_NAME,
  TOP_USERS_COUNT,
  TOP_USERS_MIN_POINTS

)
values (
  210011,
  21001,
  'WC2014_1',
  'Alle',
  3,
  1
);

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  7,
  21,
  'I',
  'WM-TIPPSPIEL 2014'
);


insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  101,
  1,
  'A',
  'Gruppe A',
  1
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  102,
  1,
  'B',
  'Gruppe B',
  2
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  103,
  1,
  'C',
  'Gruppe C',
  3
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  104,
  1,
  'D',
  'Gruppe D',
  4
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  105,
  1,
  'E',
  'Gruppe E',
  5
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  106,
  1,
  'F',
  'Gruppe F',
  6
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  107,
  1,
  'G',
  'Gruppe G',
  7
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  108,
  1,
  'H',
  'Gruppe H',
  8
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  109,
  1,
  'F8',
  'Achtelfinale',
  9
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  110,
  1,
  'F4',
  'Viertelfinale',
  10
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  111,
  1,
  'F2',
  'Halbfinale',
  11
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  112,
  1,
  'F3',
  'Spiel um den dritten Platz',
  12
);

insert into DTC_MATCH_GROUP (
  MATCH_GROUP_ID,
  TIP_GAME_ID,
  MATCH_GROUP_CODE,
  MATCH_GROUP_NAME,
  SORT_ORDER
)
values (
  113,
  1,
  'F1',
  'Finale',
  13
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  101,
  1,
  'A1',
  'Brasilien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  102,
  1,
  'A2',
  'Kroatien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  103,
  1,
  'A3',
  'Mexiko',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  104,
  1,
  'A4',
  'Kamerun',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  105,
  1,
  'B1',
  'Spanien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  106,
  1,
  'B2',
  'Niederlande',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  107,
  1,
  'B3',
  'Chile',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  108,
  1,
  'B4',
  'Australien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  109,
  1,
  'C1',
  'Kolumbien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  110,
  1,
  'C2',
  'Griechenland',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  111,
  1,
  'C3',
  'Elfenbeinküste',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  112,
  1,
  'C4',
  'Japan',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  113,
  1,
  'D1',
  'Uruguay',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  114,
  1,
  'D2',
  'Costa Rica',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  115,
  1,
  'D3',
  'England',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  116,
  1,
  'D4',
  'Italien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  117,
  1,
  'E1',
  'Schweiz',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  118,
  1,
  'E2',
  'Ecuador',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  119,
  1,
  'E3',
  'Honduras',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  120,
  1,
  'E4',
  'Frankreich',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  121,
  1,
  'F1',
  'Argentinien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  122,
  1,
  'F2',
  'Bosnien-Herzigowina',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  123,
  1,
  'F3',
  'Iran',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  124,
  1,
  'F4',
  'Nigeria',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  125,
  1,
  'G1',
  'Deutschland',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  126,
  1,
  'G2',
  'Portugal',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  127,
  1,
  'G3',
  'Ghana',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  128,
  1,
  'G4',
  'USA',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  129,
  1,
  'H1',
  'Belgien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  130,
  1,
  'H2',
  'Algerien',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  131,
  1,
  'H3',
  'Russland',
  1
);

insert into DTC_PLAYER (
  PLAYER_ID,
  TIP_GAME_ID,
  PLAYER_CODE,
  PLAYER_NAME,
  ACTIVE
)
values (
  132,
  1,
  'H4',
  'Südkorea',
  1
);


insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  101,
  1,
  101,
  to_date('2014-06-12 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  101,
  102,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-12 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  102,
  1,
  101,
  to_date('2014-06-13 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  103,
  104,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-13 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  2
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  103,
  1,
  101,
  to_date('2014-06-17 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  101,
  103,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-17 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  17
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  104,
  1,
  101,
  to_date('2014-06-18 20:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  104,
  102,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-18 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  18
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  105,
  1,
  101,
  to_date('2014-06-23 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  101,
  104,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  33
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  106,
  1,
  101,
  to_date('2014-06-23 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  102,
  103,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  34
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  107,
  1,
  102,
  to_date('2014-06-13 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  105,
  106,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-13 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  3
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  108,
  1,
  102,
  to_date('2014-06-14 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  107,
  108,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-13 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  4
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  109,
  1,
  102,
  to_date('2014-06-18 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  105,
  107,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-18 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  19
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  110,
  1,
  102,
  to_date('2014-06-18 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  108,
  106,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-18 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  20
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  111,
  1,
  102,
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  108,
  105,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  35
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  112,
  1,
  102,
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  106,
  107,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-23 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  36
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  113,
  1,
  103,
  to_date('2014-06-14 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  109,
  110,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-14 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  5
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  114,
  1,
  103,
  to_date('2014-06-15 03:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  111,
  112,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-14 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  6
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  115,
  1,
  103,
  to_date('2014-06-19 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  109,
  111,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-19 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  21
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  116,
  1,
  103,
  to_date('2014-06-20 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  112,
  110,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-19 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  22
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  117,
  1,
  103,
  to_date('2014-06-24 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  112,
  109,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  37
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  118,
  1,
  103,
  to_date('2014-06-24 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  110,
  111,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  38
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  119,
  1,
  104,
  to_date('2014-06-14 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  113,
  114,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-14 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  7
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  120,
  1,
  104,
  to_date('2014-06-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  115,
  116,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-14 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  8
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  121,
  1,
  104,
  to_date('2014-06-19 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  113,
  115,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-19 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  23
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  122,
  1,
  104,
  to_date('2014-06-20 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  116,
  114,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-20 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  24
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  123,
  1,
  104,
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  116,
  113,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  39
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  124,
  1,
  104,
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  114,
  115,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-24 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  40
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  125,
  1,
  105,
  to_date('2014-06-15 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  117,
  118,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-15 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  9
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  126,
  1,
  105,
  to_date('2014-06-15 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  119,
  120,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-15 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  10
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  127,
  1,
  105,
  to_date('2014-06-20 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  117,
  120,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-20 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  25
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  128,
  1,
  105,
  to_date('2014-06-21 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  119,
  118,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-20 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  26
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  129,
  1,
  105,
  to_date('2014-06-25 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  119,
  117,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  41
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  130,
  1,
  105,
  to_date('2014-06-25 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  118,
  120,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  42
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  131,
  1,
  106,
  to_date('2014-06-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  121,
  122,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-15 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  11
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  132,
  1,
  106,
  to_date('2014-06-16 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  123,
  124,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-16 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  12
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  133,
  1,
  106,
  to_date('2014-06-21 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  121,
  123,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-21 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  27
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  134,
  1,
  106,
  to_date('2014-06-22 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  124,
  122,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-21 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  28
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  135,
  1,
  106,
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  124,
  121,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  43
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  136,
  1,
  106,
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  122,
  123,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-25 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  44
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  137,
  1,
  107,
  to_date('2014-06-16 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  125,
  126,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-16 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  13
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  138,
  1,
  107,
  to_date('2014-06-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  127,
  128,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-16 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  14
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  139,
  1,
  107,
  to_date('2014-06-21 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  125,
  127,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-21 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  29
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  140,
  1,
  107,
  to_date('2014-06-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  128,
  126,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-22 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  30
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  141,
  1,
  107,
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  128,
  125,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  45
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  142,
  1,
  107,
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  126,
  127,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  46
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  143,
  1,
  108,
  to_date('2014-06-17 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  129,
  130,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-17 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  15
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  144,
  1,
  108,
  to_date('2014-06-18 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  131,
  132,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-17 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  16
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  145,
  1,
  108,
  to_date('2014-06-22 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  129,
  131,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-22 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  31
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  146,
  1,
  108,
  to_date('2014-06-22 21:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  132,
  130,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-22 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  32
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  147,
  1,
  108,
  to_date('2014-06-26 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  132,
  129,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  47
);

insert into DTC_MATCH (
  MATCH_ID,
  TIP_GAME_ID,
  MATCH_GROUP_ID,
  MATCH_DATE,
  PLAYER_1_ID,
  PLAYER_2_ID,
  TIP_START_DATE,
  TIP_END_DATE,
  SORT_ORDER
)
values (
  148,
  1,
  108,
  to_date('2014-06-26 22:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  130,
  131,
  to_date('2014-05-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-06-26 18:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  48
);


commit;