/*
  Inserts test car model options data (2021) 

  (c) 2021 Baader Computer, Simon Kohout

*/

begin transaction;

insert into lca_car_model_option (car_model_option_id,car_model_id,car_model_option_code,car_model_option_name,car_model_option_type,price,sort_order)
select (car_model_id::text||'1')::DECIMAL,car_model_id,'ZH4F','17 Alloy wheels CROSS BLACK','O',1000,1 from lca_car_model where car_model_id<99999 and year>=2020;

insert into lca_car_model_option (car_model_option_id,car_model_id,car_model_option_code,car_model_option_name,car_model_option_type,price,sort_order)
select (car_model_id::text||'2')::DECIMAL,car_model_id,'0370','Adjustable steering wheel','O',1200,2 from lca_car_model where car_model_id<99999 and year>=2020;

insert into lca_car_model_option (car_model_option_id,car_model_id,car_model_option_code,car_model_option_name,car_model_option_type,price,sort_order)
select (car_model_id::text||'3')::DECIMAL,car_model_id,'VB04','Dark black, white leather','C',654,3 from lca_car_model where car_model_id<99999 and year>=2020;

insert into lca_car_model_option (car_model_option_id,car_model_id,car_model_option_code,car_model_option_name,car_model_option_type,price,sort_order)
select (car_model_id::text||'4')::DECIMAL,car_model_id,'D327','Winter package','P',654,4 from lca_car_model where car_model_id<99999 and year>=2020;

insert into lca_car_model_option (car_model_option_id,car_model_id,car_model_option_code,car_model_option_name,car_model_option_type,price,sort_order)
select (car_model_id::text||'5')::DECIMAL,car_model_id,'WAAA','Driver seat with massage function','O',654,5 from lca_car_model where car_model_id<99999 and year>=2020;

insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10121,1012,105021,10,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10111,1011,105012,8,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10131,1013,105023,13,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10141,1014,105031,15,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (50211,5021,210012,7,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (40111,4011,105013,6,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (40121,4012,105021,8,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (40211,4021,115012,9,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10211,1021,115013,12,null);
insert into dpr_protocol_car_model_option(protocol_car_model_option_id,protocol_car_model_id,car_model_option_id,discount,discount_amount)
values (10221,1022,115021,11,null);

commit;