/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Users --------------------------------

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible
)
values (
  2,
  'TKING',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Ted',
  'King',
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  20,
  2,
  4,
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  21,
  2,
  4,
  2
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsible
)
values (
  20,
  2,
  101,
  1,
  1
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsible
)
values (
  21,
  2,
  1,
  2,
  1
);



insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible
)
values (
  3,
  'CMEYER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Chris',
  'Meyer',
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  30,
  3,
  4,
  1
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsible
)
values (
  30,
  3,
  102,
  1,
  1
);


-- Tasks --------------------------------

insert into dta_task (
  task_id,
  last_task_history_id,
  mandant_id,
  dealer_id,
  task_category_id,
  serial_action_id,
  task_created_by,
  task_created_at,
  description
)
values (
  1,
  null,
  1,
  1001,
  1,
  null,
  1,
  CONVERT(Datetime, '2013-02-04 15:25:25', 20),
  'Test task #1'
);

insert into dta_task_history (
  task_history_id,
  task_id,
  deadline,
  state,
  state_changed_by,
  state_changed_at,
  responsible_user_id,
  comment
)
values (
  11,
  1,
  CONVERT(Datetime, '2013-02-10 10:00:00', 20),
  'O',
  1,
  CONVERT(Datetime, '2013-02-04 15:25:25', 20),
  3,
  null
);

update dta_task
set last_task_history_id = 11
where task_id = 1;



insert into dta_task (
  task_id,
  last_task_history_id,
  mandant_id,
  dealer_id,
  task_category_id,
  serial_action_id,
  task_created_by,
  task_created_at,
  description
)
values (
  2,
  null,
  1,
  1001,
  2,
  null,
  1,
  CONVERT(Datetime, '2013-01-30 15:25:25', 20),
  'Test task #2'
);

insert into dta_task_history (
  task_history_id,
  task_id,
  deadline,
  state,
  state_changed_by,
  state_changed_at,
  responsible_user_id,
  comment
)
values (
  21,
  2,
  CONVERT(Datetime, '2013-02-01 10:00:00', 20),
  'O',
  1,
  CONVERT(Datetime, '2013-01-30 15:25:25', 20),
  3,
  null
);

update dta_task
set last_task_history_id = 21
where task_id = 2;


insert into dta_task (
  task_id,
  last_task_history_id,
  mandant_id,
  dealer_id,
  task_category_id,
  serial_action_id,
  task_created_by,
  task_created_at,
  description
)
values (
  3,
  null,
  1,
  null,
  8,
  null,
  3,
  CONVERT(Datetime, '2013-02-04 12:20:00', 20),
  'Test task #3'
);

insert into dta_task_history (
  task_history_id,
  task_id,
  deadline,
  state,
  state_changed_by,
  state_changed_at,
  responsible_user_id,
  comment
)
values (
  31,
  3,
  CONVERT(Datetime, '2013-02-28 10:00:00', 20),
  'O',
  3,
  CONVERT(Datetime, '2013-02-04 12:20:00', 20),
  3,
  null
);

insert into dta_task_history (
  task_history_id,
  task_id,
  deadline,
  state,
  state_changed_by,
  state_changed_at,
  responsible_user_id,
  comment
)
values (
  32,
  3,
  CONVERT(Datetime, '2013-02-28 10:00:00', 20),
  'P',
  3,
  CONVERT(Datetime, '2013-02-04 12:25:00', 20),
  3,
  'Task in progress ...'
);


update dta_task
set last_task_history_id = 32
where task_id = 3;


update dta_task 
set create_date = current_timestamp,  change_date = current_timestamp;

update dta_task_history 
set create_date = current_timestamp,  change_date = current_timestamp;

update dsy_user 
set create_date = current_timestamp,  change_date = current_timestamp;

commit;

