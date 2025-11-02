/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

INSERT INTO dsc_dealer_group_def
(dealer_group_def_id, competition_id, dealer_group_name, dealer_group_code)
VALUES ('1','5', 'Händler Gruppe 1', 'DT12011_1');

INSERT INTO dsc_dealer_group_def
(dealer_group_def_id, competition_id, dealer_group_name, dealer_group_code)
VALUES ('2','5', 'Händler Gruppe 2', 'DT12011_2');

INSERT INTO dsc_dealer_group_def
(dealer_group_def_id, competition_id, dealer_group_name, dealer_group_code)
VALUES ('3','5', 'Händler Gruppe 3', 'DT12011_3');

COMMIT;

