/*
  Update "Belgium" market settings for the TEST environment

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set is_login_enabled = true
where market_id = 10;

commit;

