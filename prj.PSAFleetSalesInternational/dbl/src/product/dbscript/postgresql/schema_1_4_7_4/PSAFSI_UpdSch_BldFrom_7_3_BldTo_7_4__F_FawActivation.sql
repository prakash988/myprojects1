/*
  FAW activation

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;
update lsy_market set is_financial_approval_supported=true;
update dsy_system_configuration set is_financial_approval_supported=true;
commit;