/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/
INSERT INTO dsc_dealer_agreement
(dealer_agreement_id, dealer_id, agreement_date, agreement_id)
VALUES ('1', '1000061', TO_DATE('10.03.11', 'DD.MM.RR'), '4');

UPDATE dsy_user 
SET email = 'jirotka@test.test'
WHERE user_id = '204';

commit;