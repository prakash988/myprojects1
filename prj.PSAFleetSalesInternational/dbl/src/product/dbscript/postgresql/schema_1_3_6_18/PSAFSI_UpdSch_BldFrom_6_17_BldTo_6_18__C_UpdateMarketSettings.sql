/*
  Updates the financial approval market settings

  (c) 2022 Baader Computer, Marketa Jarkovska

*/

begin transaction;

update lsy_market
set customer_national_ident_name = 'Customer Identification'
where market_id = 7;

update lsy_market
set customer_national_ident_name = 'NIF'
where market_id = 2;

update lsy_market
set customer_national_ident_name = 'SIREN'
where market_id = 6;

commit;