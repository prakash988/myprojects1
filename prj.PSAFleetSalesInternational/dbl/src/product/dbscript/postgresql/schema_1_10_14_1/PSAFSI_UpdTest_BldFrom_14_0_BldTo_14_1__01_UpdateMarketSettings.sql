/*
  Update of the market settings

  (c) 2024 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set is_customer_protocol_mass_creation_supported = true
where market_id = 2;

commit;