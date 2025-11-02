/*
  Inserts the missing KAM sales areas

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lsy_sales_area
set is_kam_sales_area = 1
where sales_area_code = '106';


insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area) 
values (
  407,
  '105',
  '105',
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
  1407,
  '105',
  '105',
  2,
  110,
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
  408,
  '103',
  '103',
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
  1408,
  '103',
  '103',
  2,
  110,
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
  409,
  '101',
  '101',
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
  1409,
  '101',
  '101',
  2,
  110,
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
  410,
  '100',
  '100',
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
  1410,
  '100',
  '100',
  2,
  110,
  1
);



commit
go


