/*
  Inserts the default data

  (c) 2013 Baader Computer, Roman Kunovsky
*/


-- Mandants --------------------------------

begin transaction;

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name
)
values (
  1,
  'P',
  'Peugeot'
);

insert into lsy_mandant (
  mandant_id,
  mandant_code,
  mandant_name
)
values (
  2,
  'C',
  'Citroen');


-- User roles -----------------------------

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  1,
  'SUPERVISOR',
  'Supervisor'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  2,
  'MANAGEMENT',
  'Direktion'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  3,
  'BACK_OFFICE',
  'Innendienst'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  4,
  'KEY_ACCOUNT_MANAGER',
  'Auﬂendienst'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  5,
  'B2B_SMALL_FLEET',
  'Distrikt Manager B2B'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  6,
  'READ_ONLY',
  'Lesezugriff'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  7,
  'CALL_CENTER',
  'Call Center'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  8,
  'SALES_MANAGER',
  'Verkaufsleiter'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  9,
  'SALESMAN',
  'Verk‰ufer'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  10,
  'MANAGING_CLERK',
  'Disponent'
);



commit;
