/*
  This script updates dealer's sales targets

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year, annual_sales_target)
  select (dealer_id*10000 + 2015), dealer_id, 2015, annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2014;

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year, annual_sales_target)
  select (dealer_id*10000 + 2016), dealer_id, 2016, annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2014;

commit;
