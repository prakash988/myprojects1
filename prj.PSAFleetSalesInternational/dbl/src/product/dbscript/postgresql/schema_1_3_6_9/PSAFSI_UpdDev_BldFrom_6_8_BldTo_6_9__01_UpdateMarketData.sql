/*
  Updates the market data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;

update lsy_market
set is_cap_reference_supported = true 
where market_id = 2;

commit;


