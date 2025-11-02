/*
  This script updates dealer's sales targets

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year, annual_sales_target)
  select (dealer_id*10000 + 2017), dealer_id, 2017, annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2016;

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year, annual_sales_target)
  select (dealer_id*10000 + 2018), dealer_id, 2018, annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2016;

commit;
