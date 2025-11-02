/*
  This script updates dealer's sales targets

  (c) 2022 Baader Computer, Simon Kohout
*/


insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20190+0) ,dealer_id, 2019,'G', annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20200+0) ,dealer_id, 2020,'G',annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20210+1),dealer_id, 2021,'S', annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;
insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20210+2),dealer_id, 2021,'C', annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;

insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20220+1),dealer_id, 2022,'S', annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;
insert into tsy_dealer_sales_target
  (dealer_sales_target_id, dealer_id, year,sale_brand, annual_sales_target)
  select (dealer_id*10000 + 20220+2),dealer_id, 2022,'C', annual_sales_target 
  from tsy_dealer_sales_target
  where year = 2018;
commit;
