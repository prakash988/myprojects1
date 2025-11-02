/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

INSERT INTO dsc_salesman_group
(salesman_group_id, salesman_group_def_id, salesman_id)
VALUES ('205', '30011', '205');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('1', '2', TO_DATE('04.03.11', 'DD.MM.RR'), '205', '205');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('2', '3', TO_DATE('04.03.11', 'DD.MM.RR'), '205', '205');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('3', '2', TO_DATE('04.03.11', 'DD.MM.RR'), '1000103', '1000103');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('4', '3', TO_DATE('04.03.11', 'DD.MM.RR'), '1000103', '1000103');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('5', '2', TO_DATE('04.03.11', 'DD.MM.RR'), '1000121', '1000121');

INSERT INTO dsc_salesman_agreement
(salesman_agreement_id, agreement_id, agreement_date, change_user_id, salesman_id)
VALUES ('6', '3', TO_DATE('04.03.11', 'DD.MM.RR'), '1000121', '1000121');

commit;