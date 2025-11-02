/*
  Inserts the default data

  (c) 2019 Baader Computer, Roman Kunovsky
*/

begin transaction
go


-- User roles -----------------------------

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  1,
  'SYS_ADM',
  'System administrator'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  2,
  'ID-ADM',
  'Innendienst_Admin'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  3,
  'ID-LES',
  'Innendienst_Lesen'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  4,
  'DL',
  'Distriktleiter'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  5,
  'RGL',
  'RGL	Regionalleiter'
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  6,
  'HDL',
  'Händler'
);

commit;
