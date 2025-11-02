/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

INSERT INTO dsc_sale_registration
(sale_registration_id, salesman_id, commission_number, commission_year, registration_date, canceled)
VALUES ('1', '205', '993247', '2011', TO_DATE('04.03.11', 'DD.MM.RR'), 0);

INSERT INTO dsc_sale_evaluation
(sale_evaluation_id, sale_registration_id, sale_evaluation_group_id)
VALUES ('1', '1', '3001');

commit;