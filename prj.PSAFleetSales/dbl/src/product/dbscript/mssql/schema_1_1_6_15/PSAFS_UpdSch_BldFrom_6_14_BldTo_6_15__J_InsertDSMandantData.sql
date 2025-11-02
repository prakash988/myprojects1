/*
  Inserts "DS" mandant data

  (c) 2018 Baader Computer, Roman Kunovsky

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
  2099,
  '99',
  '99',
  3,
  210,
  1
);

commit
go
