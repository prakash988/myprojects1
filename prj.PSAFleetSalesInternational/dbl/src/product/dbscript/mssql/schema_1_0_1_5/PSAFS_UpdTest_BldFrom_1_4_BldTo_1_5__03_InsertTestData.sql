/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Contacts --------------------------------

insert into dco_contact (
  contact_id,
  dealer_id,
  customer_id,
  contact_state,
  contact_type,
  contact_start_date,
  contact_end_date,
  contact_by,
  contact_at,
  contact_category_id,
  customer_buy_phase_state,
  is_confidential,
  create_date,
  change_date
)
values (
  1,
  null,
  1,
  'C',
  'R',
  CONVERT(Datetime, '2013-08-31 10:30:00', 20),
  CONVERT(Datetime, '2013-08-31 12:30:00', 20),
  2,
  CONVERT(Datetime, '2013-09-01 09:30:00', 20),
  5,
  'H',
  0,
  current_timestamp,
  current_timestamp
);

insert into dco_contact_participant (
  contact_participant_id,
  contact_id,
  dealer_person_id,
  customer_person_id,
  create_date,
  change_date
)
values (
  11,
  1,
  null,
  12,
  current_timestamp,
  current_timestamp
)

insert into dco_contact (
  contact_id,
  dealer_id,
  customer_id,
  contact_state,
  contact_type,
  contact_start_date,
  contact_end_date,
  contact_by,
  contact_at,
  contact_category_id,
  customer_buy_phase_state,
  is_confidential,
  create_date,
  change_date
)
values (
  2,
  1003,
  null,
  'C',
  'R',
  CONVERT(Datetime, '2013-09-10 12:30:00', 20),
  CONVERT(Datetime, '2013-09-10 14:00:00', 20),
  2,
  CONVERT(Datetime, '2013-09-11 09:30:00', 20),
  91,
  null,
  0,
  current_timestamp,
  current_timestamp
);

insert into dco_contact_participant (
  contact_participant_id,
  contact_id,
  dealer_person_id,
  customer_person_id,
  create_date,
  change_date
)
values (
  21,
  2,
  10031,
  null,
  current_timestamp,
  current_timestamp
)

insert into dco_contact_participant (
  contact_participant_id,
  contact_id,
  dealer_person_id,
  customer_person_id,
  create_date,
  change_date
)
values (
  22,
  2,
  10032,
  null,
  current_timestamp,
  current_timestamp
)

insert into dco_contact_protocol (
  contact_protocol_id,
  contact_id,
  keyword,
  description,
  deadline,
  sort_order,
  create_date,
  change_date
)
values (
  21,
  2,
  'test',
  'test decription',
  null,
  1,
  current_timestamp,
  current_timestamp
)

commit;


