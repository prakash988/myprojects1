/*
  Insert new sales areas

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction
go

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  400,
  '110',
  '110',
  1,
  10
);
  
  
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  1400,
  '110',
  '110',
  2,
  110
);
    
    
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  401,
  '111',
  '111',
  1,
  10
);
  
  
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  1401,
  '111',
  '111',
  2,
  110
);
        
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  402,
  '112',
  '112',
  1,
  10
);
  
  
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  1402,
  '112',
  '112',
  2,
  110
);
    

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  403,
  '113',
  '113',
  1,
  10
);
  
  
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  1403,
  '113',
  '113',
  2,
  110
);
     
     
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  404,
  '114',
  '114',
  1,
  10
);
  
  
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id)
values (
  1404,
  '114',
  '114',
  2,
  110
);
            

commit;