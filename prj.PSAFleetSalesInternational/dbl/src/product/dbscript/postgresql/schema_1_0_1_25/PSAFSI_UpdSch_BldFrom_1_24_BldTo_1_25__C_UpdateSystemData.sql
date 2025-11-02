/*
  Updates the system data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_currency
set external_currency_code = 'EUR'
where currency_id = 1;

commit;

