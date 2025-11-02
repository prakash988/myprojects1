/*
  Inserts new sales areas

  (c) 2017 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  415,
  '115',
  '115',
  1,
  10,
  1
);

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area)
values (
  1415,
  '115',
  '115',
  2,
  110,
  1
);

commit;
go

