/*
  Updates the car mode sets 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2161, 2, 2018, '2018-C00462', 'BERLINGO MULTISPACE BITTE NICHT BESTELLEN', '1CB9AFGKES04DS41', 1, '1CB9AFGKES04DS', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2162, 2, 2018, '2018-C00463', 'SpaceTourer Rip Curl M BlueHDi 150 S&S', '1CK0NNPKBKB0B3C0', 1, '1CK0NNPKBKB0B3', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2163, 2, 2018, '2018-C00464', 'SpaceTourer Rip Curl M BlueHDi 180 S&S EAT8', '1CK0NNPPG1B0B3C0', 1, '1CK0NNPPG1B0B3', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2164, 2, 2018, '2018-C00465', 'SpaceTourer Business Lounge M BlueHDi 180 S&S EAT8', '1CK0NNSPG1B0A0C0', 1, '1CK0NNSPG1B0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2165, 2, 2018, '2018-C00466', 'SpaceTourer Rip Curl XL BlueHDi 180 S&S EAT8', '1CK0NPPPG1B0B3C0', 1, '1CK0NPPPG1B0B3', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');


insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  2461 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC)),
  2,
  cm.car_model_id,
  461 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC))
from lca_car_model cm
where cm.car_model_id between 2161 and 2165;



insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2157, 1, 2018, '2018-P00415', 'Expert Premium Cool Edition L2 BlueHDi 120', '2PK0F2NKV6B09SC0', 1, '2PK0F2NKV6B09S', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2158, 1, 2018, '2018-P00416', 'Expert Premium Cool Edition L3 BlueHDi 120', '2PK0F3NKV6B09SC0', 1, '2PK0F3NKV6B09S', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2159, 1, 2018, '2018-P00417', 'Boxer Kombi Active L1H1 - nich tbestellen -', '2PU91RHKW604CAC0', 1, '2PU91RHKW604CA', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2160, 1, 2018, '2018-P00418', 'Boxer Kombi Active L2H2 333 BlueHDi 160', '2PU93VHKY604CAC0', 1, '2PU93VHKY604CA', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  1414 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC)),
  1,
  cm.car_model_id,
  414 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC))
from lca_car_model cm
where cm.car_model_id between 2157 and 2160;


update dca_car_model_number_sequence
set next_car_model_number = 419
where car_model_number_sequence_id = 1;

update dca_car_model_number_sequence
set next_car_model_number = 467
where car_model_number_sequence_id = 2;


select car_model_name, count(*) 
from lca_car_model
where mandant_id = 1
group by car_model_name
having count(*) > 1;

select lcdv_code, count(*) 
from lca_car_model
where mandant_id = 1
group by lcdv_code
having count(*) > 1;


select car_model_name, count(*) 
from lca_car_model
where mandant_id = 2
group by car_model_name
having count(*) > 1;

select lcdv_code, count(*) 
from lca_car_model
where mandant_id = 2
group by lcdv_code
having count(*) > 1;

commit
go


