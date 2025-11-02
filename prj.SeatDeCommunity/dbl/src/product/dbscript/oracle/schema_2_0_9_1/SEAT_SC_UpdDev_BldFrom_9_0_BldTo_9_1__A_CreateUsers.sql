/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

INSERT INTO "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
VALUES ('202', '202', 'Rudolf', 'Rudolf', 'Blažek');

INSERT INTO "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
VALUES ('203', '203', 'Lorenc', 'Antonin', 'Lorenc');

INSERT INTO "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
VALUES ('204', '204', 'AutoDealer', 'Pavel', 'Jirotka');

INSERT INTO "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
VALUES ('205', '205', 'Smutny', 'Jan', 'Smutny');

INSERT INTO dsy_salesman
(salesman_id, seat_bank_number, seat_number, salesman_type, dealer_id, change_user_id)
VALUES ('205', 'DD5874EA', 'DEW57812', 'U', '1000066', '205');

INSERT INTO dsc_salesman_agreement
(agreement_id, salesman_agreement_id, salesman_id, create_user_id, agreement_date)
VALUES ('1', '205', '205', '205', TO_DATE('03.03.11', 'DD.MM.RR'));

commit;
