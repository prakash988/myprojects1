/*
  Updates the financial approval market settings

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set is_financial_approval_supported = true
where market_id = 2;

update dsy_system_configuration
set is_financial_approval_supported = true
where market_mandant_id in (21, 22, 23, 24);

commit;

