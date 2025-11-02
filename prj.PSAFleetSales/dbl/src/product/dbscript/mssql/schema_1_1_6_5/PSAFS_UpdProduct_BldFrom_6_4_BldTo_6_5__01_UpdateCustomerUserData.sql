/*
  Updates productive data

  (c) 2018 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dcu_customer_user
set password_sent_at = '2018-05-25 00:00:00.000'
where first_login_date is not null and password_sent_at is not null;

commit;

