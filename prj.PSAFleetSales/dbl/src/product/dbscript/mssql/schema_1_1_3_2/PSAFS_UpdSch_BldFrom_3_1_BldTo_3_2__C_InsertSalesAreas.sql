/*
  Insert new sales areas

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction
go

/*insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_virtual)
values (
  406,
  '106',
  '106',
  1,
  10,
  0
);*/
  

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_virtual)
values (
  1406,
  '106',
  '106',
  2,
  110,
  0
);
  
            
commit;