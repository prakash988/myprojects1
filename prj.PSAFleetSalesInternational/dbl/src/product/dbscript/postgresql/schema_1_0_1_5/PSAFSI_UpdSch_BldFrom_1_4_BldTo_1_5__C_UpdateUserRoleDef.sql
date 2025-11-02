/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;


insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	18,
	'N_POA',
	'National POA'
);


insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	21,
	'I_BACK_OFFICE',
	'International Back Office'
);

insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	22,
	'I_POA',
	'International POA'
);

insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	23,
	'I_HEAD_OF_KEY_ACCOUNT_MANAGER',
	'IKAM Manager'
);

insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	24,
	'I_KEY_ACCOUNT_MANAGER',
	'IKAM'
);

insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	25,
	'I_MARKETING',
	'International Marketing'
);

insert into lsy_user_role_def (
	user_role_def_id,
	user_role_code,
	user_role_name
)
values (
	26,
	'I_READ_ONLY',
	'International Read Only'
);


commit;


