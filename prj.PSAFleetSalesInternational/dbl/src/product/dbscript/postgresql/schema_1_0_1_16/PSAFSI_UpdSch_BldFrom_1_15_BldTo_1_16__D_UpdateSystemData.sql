/*
  Updates the system data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set market_code = 'DE'
where market_id = 2;

commit;


