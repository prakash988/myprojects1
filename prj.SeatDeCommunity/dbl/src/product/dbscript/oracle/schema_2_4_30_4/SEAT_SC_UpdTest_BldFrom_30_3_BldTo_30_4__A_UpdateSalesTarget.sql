/*
  This script updates dealer's sales targets

  (c) 2015 Baader Computer, Jiri Pergl
*/

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year, annual_sales_target)
  select (dealer_id*10000 + 2014), dealer_id, 2014, annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2013;
  
commit;
