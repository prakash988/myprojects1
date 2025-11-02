/*
  Inserts test data

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

insert into lcu_contract_condition_special_bonus (
  contract_condition_special_bonus_id,
  contract_condition_id,
  action_code,
  action_name
)
values (
  4801,
  48,
  'SB0001',
  'Inzahlungnahme-Prämie'
);

insert into lcu_contract_condition_special_bonus (
  contract_condition_special_bonus_id,
  contract_condition_id,
  action_code,
  action_name
)
values (
  4802,
  48,
  'SB0002',
  'Barprämie'
);


commit;
go

