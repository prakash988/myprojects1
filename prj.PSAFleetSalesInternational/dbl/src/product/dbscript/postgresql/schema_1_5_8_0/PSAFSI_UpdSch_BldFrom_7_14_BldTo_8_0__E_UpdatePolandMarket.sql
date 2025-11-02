/*
  Update the Polish market

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set currency_id = 14
where market_id = 9;

commit;

