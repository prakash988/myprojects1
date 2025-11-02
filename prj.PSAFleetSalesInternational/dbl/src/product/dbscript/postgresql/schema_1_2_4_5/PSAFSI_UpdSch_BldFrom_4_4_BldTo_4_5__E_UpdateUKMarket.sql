/*
  Inserts the UK market

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set currency_id = 9
where market_id = 7;

commit;


