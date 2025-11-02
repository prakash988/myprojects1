/*
  Updates the financial approval email notification data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dfa_financial_approval_email_notification
set market_id = null
where financial_approval_email_notification_id = 1;

commit;
