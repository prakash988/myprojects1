

begin transaction
go


insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
 )
values (
  1001,
  'D899534',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'OPV',
  'testuser#1',
  1,
  1
)
go

insert into esy_sso_user (
  sso_user_id,
  user_ident,
  mandant_id,
  user_id,
  first_name,
  last_name,
  rrdi_number,
  active
)
values (
  1001,
  'D899534',
  2,
  1001,
  'OPV',
  'testuser#1',
  '444444X',
  1
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  1001,
  1001,
  10,
  2
)
go


insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
 )
values (
  1002,
  'D899550',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'OPV',
  'testuser#2',
  1,
  1
)
go

insert into esy_sso_user (
  sso_user_id,
  user_ident,
  mandant_id,
  user_id,
  first_name,
  last_name,
  rrdi_number,
  active
)
values (
  1002,
  'D899550',
  2,
  1002,
  'OPV',
  'testuser#2',
  '444444X',
  1
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  1002,
  1002,
  10,
  2
)
go

insert into dsy_dealer (
  dealer_id,
  dealer_number,
  rrdi_number,
  mandant_id,
  dealer_name,
  sales_area_id,
  dealer_status_id,
  is_mandant_dealer,
  is_owned_by_mandant,
  sales_contract,
  service_contract,
  spare_parts_sales_contract
)
values (
  1001,
  '444444',
  '444444X',
  2,
  'OPV test dealer',
  1055,
  1,
  0,
  0,
  1,
  0,
  0
)
go

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  first_name,
  last_name,
  sso_user_id,
  active
)
values (
  1001,
  1001,
  'OPV',
  'testuser#1',  
  1001,
  1
)
go

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  first_name,
  last_name,
  sso_user_id,
  active
)
values (
  1002,
  1001,
  'OPV',
  'testuser#2',  
  1002,
  1
)
go



insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
 )
values (
  1003,
  'D899444',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'OPV',
  'testuser#3',
  1,
  1
)
go

insert into esy_sso_user (
  sso_user_id,
  user_ident,
  mandant_id,
  user_id,
  first_name,
  last_name,
  rrdi_number,
  active
)
values (
  1003,
  'D899444',
  1,
  1003,
  'OPV',
  'testuser#3',
  (select rrdi_number from dsy_dealer where dealer_number = '111111' and mandant_id = 1),
  1
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  1003,
  1003,
  8,
  1
)
go


insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
 )
values (
  1004,
  'D899585',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'OPV',
  'testuser#4',
  1,
  1
)
go

insert into esy_sso_user (
  sso_user_id,
  user_ident,
  mandant_id,
  user_id,
  first_name,
  last_name,
  rrdi_number,
  active
)
values (
  1004,
  'D899585',
  1,
  1004,
  'OPV',
  'testuser#4',
  (select rrdi_number from dsy_dealer where dealer_number = '111111' and mandant_id = 1),
  1
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  1004,
  1004,
  9,
  1
)
go

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  first_name,
  last_name,
  sso_user_id,
  active
)
values (
  1003,
  (select dealer_id from dsy_dealer where dealer_number = '111111' and mandant_id = 1),
  'OPV',
  'testuser#3',  
  1003,
  1
)
go

insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  first_name,
  last_name,
  sso_user_id,
  active
)
values (
  1004,
  (select dealer_id from dsy_dealer where dealer_number = '111111' and mandant_id = 1),
  'OPV',
  'testuser#4',  
  1004,
  1
)
go



commit
go