/*
  Updates test data

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- users --------------------------------

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  active,
  contact_documentation_max_days,
  create_date,
  change_date
)
values (
  18,
  '102437_BERGMANN',
  '356a192b7913b04c54574d18c28d46e6395428ab', /* 1 */
  'Martin',
  'Bergmann',
  'martin.bergmann@test.bc',
  1,
  1,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  180,
  18,
  15,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  active,
  contact_documentation_max_days,
  create_date,
  change_date
)
values (
  19,
  '102437_WERNER',
  'da4b9237bacccdf19c0760cab7aec4a8359010b0', /* 2 */
  'Jochen',
  'Werner',
  'jochen.werner@test.bc',
  1,
  1,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  190,
  19,
  16,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

-- customer data --------------------------------

update dcu_customer
set max_customer_users = 3
where customer_id = 1;


insert into dcu_customer_user (
  customer_user_id,
  customer_id,
  user_id,
  salutation_id,
  job_name,
  street,
  street_number,
  city,
  zip,
  business_phone,
  fax,
  password_sent_by,
  password_sent_at,
  first_login_date
)
values (
  11,
  1,
  18,
  1,
  null,
  'Campus Kronberg',
  '12',
  'Kronberg',
  '61476',
  '06196 / 5760',
  null,
  5,
  '2015-11-20 16:30:25',
  '2015-11-24 08:13:15'
);

insert into dcu_customer_user (
  customer_user_id,
  customer_id,
  user_id,
  salutation_id,
  job_name,
  street,
  street_number,
  city,
  zip,
  business_phone,
  fax,
  password_sent_by,
  password_sent_at,
  first_login_date
)
values (
  12,
  1,
  19,
  1,
  null,
  'Campus Kronberg',
  '12',
  'Kronberg',
  '61476',
  '06196 / 5760',
  null,
  18,
  '2015-11-25 14:30:25',
  '2015-11-26 07:00:00'
);
  
  
commit;

