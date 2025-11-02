/*
  Updates the car mode sets 

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2266, 2, 2018, '2018-C00486', 'Berlingo Start XL PureTech 110 Stop&Start', '1CK9CLFLGKB0A010', 1, '1CK9CLFLGKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2267, 2, 2018, '2018-C00487', 'Berlingo Start XL BlueHDi 100', '1CK9CLFMD5B0A010', 1, '1CK9CLFMD5B0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2268, 2, 2018, '2018-C00488', 'Berlingo Live XL PureTech 110 Stop&Start', '1CK9CLPLGKB0A010', 1, '1CK9CLPLGKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2269, 2, 2018, '2018-C00489', 'Berlingo Live XL BlueHDi 130 Stop&Start', '1CK9CLPMAKB0A010', 1, '1CK9CLPMAKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2270, 2, 2018, '2018-C00490', 'Berlingo Feel XL PureTech 110 Stop&Start', '1CK9CLSLGKB0A010', 1, '1CK9CLSLGKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2271, 2, 2018, '2018-C00491', 'Berlingo Feel XL BlueHDi 130 Stop&Start EAT8', '1CK9CLSMA1B0A010', 1, '1CK9CLSMA1B0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2272, 2, 2018, '2018-C00492', 'Berlingo Feel XL BlueHDi 130 Stop&Start', '1CK9CLSMAKB0A010', 1, '1CK9CLSMAKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2273, 2, 2018, '2018-C00493', 'Berlingo Shine XL PureTech 110 Stop&Start', '1CK9CLVLGKB0A010', 1, '1CK9CLVLGKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2274, 2, 2018, '2018-C00494', 'Berlingo Shine XL BlueHDi 130 Stop&Start EAT8', '1CK9CLVMA1B0A010', 1, '1CK9CLVMA1B0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2275, 2, 2018, '2018-C00495', 'Berlingo Shine XL BlueHDi 130 Stop&Start', '1CK9CLVMAKB0A010', 1, '1CK9CLVMAKB0A0', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-06-27 12:00:00.000');

insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  2486 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC)),
  2,
  cm.car_model_id,
  486 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC))
from lca_car_model cm
where cm.car_model_id between 2266 and 2275;


insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2248, 1, 2018, '2018-P00482', 'Traveller Flatrate L2 BlueHDi 150 S&S', '1PK0NNPKBKB09XC0', 1, '1PK0NNPKBKB09X', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2249, 1, 2018, '2018-P00483', '5008 Active inkl. Business Paket PureTech 130 EAT8', '1PP7CMHLH1B0BUC4', 1, '1PP7CMHLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2250, 1, 2018, '2018-P00484', '5008 Active inkl. Business Paket PureTech 130', '1PP7CMHLHKB0BUC4', 1, '1PP7CMHLHKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2251, 1, 2018, '2018-P00485', '5008 Allure inkl. Business Paket PureTech 130 EAT8', '1PP7CMPLH1B0BUC4', 1, '1PP7CMPLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2252, 1, 2018, '2018-P00486', '5008 Allure inkl. Business Paket PureTech 130', '1PP7CMPLHKB0BUC4', 1, '1PP7CMPLHKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2253, 1, 2018, '2018-P00487', '5008 Allure inkl. Business Paket BlueHDi 130 EAT8', '1PP7CMPMA1B0BUC4', 1, '1PP7CMPMA1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2254, 1, 2018, '2018-P00488', '5008 Allure inkl. Business Paket BlueHDi 130', '1PP7CMPMAKB0BUC4', 1, '1PP7CMPMAKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2255, 1, 2018, '2018-P00489', '3008 Active inkl. Business Paket PureTech 130 EAT8', '1PP8SYHLH1B0BUC4', 1, '1PP8SYHLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2256, 1, 2018, '2018-P00490', '3008 Active inkl. Business Paket PureTech 130', '1PP8SYHLHKB0BUC4', 1, '1PP8SYHLHKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2257, 1, 2018, '2018-P00491', '3008 Allure inkl. Business Paket PureTech 130 EAT8', '1PP8SYPLH1B0BUC4', 1, '1PP8SYPLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2258, 1, 2018, '2018-P00492', '3008 Allure inkl. Business Paket PureTech 130', '1PP8SYPLHKB0BUC4', 1, '1PP8SYPLHKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2259, 1, 2018, '2018-P00493', '3008 Allure inkl. Business Paket BlueHDi 130 EAT8', '1PP8SYPMA1B0BUC4', 1, '1PP8SYPMA1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2260, 1, 2018, '2018-P00494', '3008 Allure inkl. Business Paket BlueHDi 130', '1PP8SYPMAKB0BUC4', 1, '1PP8SYPMAKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2261, 1, 2018, '2018-P00495', '308 SW Active PureTech 130 EAT8 inkl. Business Paket', '1PT9C5LLH1B0BUD0', 1, '1PT9C5LLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2262, 1, 2018, '2018-P00496', '308 SW Allure PureTech 130 EAT8 inkl. Business Paket', '1PT9C5PLH1B0BUD0', 1, '1PT9C5PLH1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2263, 1, 2018, '2018-P00497', '308 SW Allure PureTech 130 inkl. Business Paket', '1PT9C5PLHKB0BUD0', 1, '1PT9C5PLHKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2264, 1, 2018, '2018-P00498', '308 SW Allure BlueHDi 130 EAT8 inkl. Business Paket', '1PT9C5PMA1B0BUD0', 1, '1PT9C5PMA1B0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');
insert into lca_car_model (car_model_id, mandant_id, year, car_model_code, car_model_name, car_model_description, active, lcdv_code, is_specific_car_model, created_by, created_at, changed_by, changed_at) values (2265, 1, 2018, '2018-P00499', '308 SW Allure BlueHDi 130 inkl. Business Paket', '1PT9C5PMAKB0BUD0', 1, '1PT9C5PMAKB0BU', 1, (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000', (select user_id from dsy_user where login_name = 'job'),  '2018-07-12 21:20:00.000');



insert into lca_car_model_set_item (
  car_model_set_item_id,
  car_model_set_id,
  car_model_id,
  sort_order
)
select 
  1481 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC)),
  1,
  cm.car_model_id,
  481 + (ROW_NUMBER() OVER(ORDER BY cm.car_model_id ASC))
from lca_car_model cm
where cm.car_model_id between 2248 and 2265;


update dca_car_model_number_sequence
set next_car_model_number = 500
where car_model_number_sequence_id = 1;

update dca_car_model_number_sequence
set next_car_model_number = 467
where car_model_number_sequence_id = 2;


select car_model_name, count(*) 
from lca_car_model
where mandant_id = 1
group by car_model_name
having count(*) > 1;

select car_model_code, count(*) 
from lca_car_model
where mandant_id = 1
group by car_model_code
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

select car_model_code, count(*) 
from lca_car_model
where mandant_id = 2
group by car_model_code
having count(*) > 1;

select lcdv_code, count(*) 
from lca_car_model
where mandant_id = 2
group by lcdv_code
having count(*) > 1;

commit
go


