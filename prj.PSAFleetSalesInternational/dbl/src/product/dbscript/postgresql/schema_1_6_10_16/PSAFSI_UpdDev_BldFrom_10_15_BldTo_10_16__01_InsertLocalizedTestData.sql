/*
  Inserts test data

  (c) 2023 Baader Computer, Simon Kohout

*/
begin
transaction;

insert into dre_resource_key(resource_key_id, resource_bundle_id, resource_key_code, resource_key_name)
values (1, 1, 'TEST1', 'TEST1');

insert into dre_localized_value(localized_value_id, locale_id, resource_key_id, value)
values (11, 1025, 1, 'End of Month');
insert into dre_localized_value(localized_value_id, locale_id, resource_key_id, value)
values (12, 1022, 1, 'Ende des Monats');

update lsy_payment_term_lead_time_type
set resource_key_id=1
where payment_term_lead_time_type_id = 11;

commit;