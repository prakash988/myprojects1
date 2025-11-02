/*
  Updates the financial approval market settings

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;

update lsy_market
set is_financial_approval_supported = true
where market_id = 1;

update dsy_system_configuration
set is_financial_approval_supported = true
where market_mandant_id in (11, 12, 13, 14);

commit;

