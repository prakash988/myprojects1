/*
  Inserts available user roles for contract types.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1064, 16, 1);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1065, 16, 2);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1066, 16, 3);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1067, 16, 4);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1068, 16, 5);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1069, 16, 6);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1070, 108, 1);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1071, 108, 2);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1072, 108, 3);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1073, 108, 4);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1074, 108, 5);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1075, 108, 6);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1076, 108, 7);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1077, 108, 11);

insert into lcu_contract_type_user_role
(contract_type_user_role_id, contract_type_id, user_role_def_id)
values (1078, 108, 12);

commit;