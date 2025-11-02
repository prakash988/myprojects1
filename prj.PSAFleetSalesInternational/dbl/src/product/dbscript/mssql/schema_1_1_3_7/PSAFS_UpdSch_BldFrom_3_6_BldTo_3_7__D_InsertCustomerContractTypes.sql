/*
  Inserts new customer contract types 

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  109,
  101,
  '109',
  'Kundengruppe "G"',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1085,
  109,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1086,
  109,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1087,
  109,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1088,
  109,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1089,
  109,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1090,
  109,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1091,
  109,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1092,
  109,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1093,
  109,
  12
);


insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  110,
  101,
  '110',
  'Kundengruppe "G+1"',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1094,
  110,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1095,
  110,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1096,
  110,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1097,
  110,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1098,
  110,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1099,
  110,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1100,
  110,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1101,
  110,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1102,
  110,
  12
);



insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  111,
  101,
  '111',
  'Kundengruppe "G+2"',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1103,
  111,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1104,
  111,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1105,
  111,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1106,
  111,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1107,
  111,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1108,
  111,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1109,
  111,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1110,
  111,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1111,
  111,
  12
);




insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  112,
  101,
  '112',
  'Kundengruppe "G+3"',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1112,
  112,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1113,
  112,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1114,
  112,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1115,
  112,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1116,
  112,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1117,
  112,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1118,
  112,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1119,
  112,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1120,
  112,
  12
);




insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  113,
  101,
  '113',
  'Kundengruppe "G+4"',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1121,
  113,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1122,
  113,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1123,
  113,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1124,
  113,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1125,
  113,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1126,
  113,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1127,
  113,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1128,
  113,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1129,
  113,
  12
);




insert into lcu_contract_type (
  contract_type_id,
  contract_type_group_id,
  contract_type_code,
  contract_type_name,
  contract_usage_type,
  for_mandant_customer,
  for_non_mandant_customer,
  active,
  action_code_supported,
  action_bonus_supported,
  contract_bonus_type
)
values (
  114,
  101,
  '114',
  'Leasinggesellschaften',
  'G',
  1,
  1,
  1,
  1,
  0,
  'D'
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1130,
  114,
  1
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1131,
  114,
  2
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1132,
  114,
  3
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1133,
  114,
  4
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1134,
  114,
  5
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1135,
  114,
  6
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1136,
  114,
  7
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1137,
  114,
  11
);

insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
values (
  1138,
  114,
  12
);


commit
go


