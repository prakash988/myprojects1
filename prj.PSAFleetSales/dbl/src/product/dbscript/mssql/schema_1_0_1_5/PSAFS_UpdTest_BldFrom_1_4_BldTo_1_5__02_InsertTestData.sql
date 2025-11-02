/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customer persons: consent to personal data processing --------------------------------

insert into dcu_consent_to_personal_data_processing (
  consent_to_personal_data_processing_id,
  customer_person_id,
  consent_given,
  consent_changed_by,
  consent_changed_at,
  phone_allowed,
  mobile_allowed,
  email_allowed,
  post_allowed,
  create_date,
  change_date
)
values (
  111,
  11,
  1,
  1,
  CONVERT(Datetime, '2013-08-31 18:30:30', 20),
  1,
  1,
  1,
  1,
  current_timestamp,
  current_timestamp
);

insert into dcu_consent_to_personal_data_processing (
  consent_to_personal_data_processing_id,
  customer_person_id,
  consent_given,
  consent_changed_by,
  consent_changed_at,
  phone_allowed,
  mobile_allowed,
  email_allowed,
  post_allowed,
  create_date,
  change_date
)
values (
  112,
  11,
  1,
  1,
  CONVERT(Datetime, '2013-09-04 11:15:00', 20),
  0,
  0,
  1,
  1,
  current_timestamp,
  current_timestamp
);

update dcu_customer_person
set last_consent_to_personal_data_processing_id = 112
where customer_person_id = 11;


-- Customer persons: interests --------------------------------

insert into dcu_customer_person_interest (
  customer_person_interest_id,
  customer_person_id,
  customer_interest_id,
  create_date,
  change_date
)
values (
  111,
  11,
  11,
  current_timestamp,
  current_timestamp
)


insert into dcu_customer_person_interest (
  customer_person_interest_id,
  customer_person_id,
  customer_interest_id,
  create_date,
  change_date
)
values (
  112,
  11,
  12,
  current_timestamp,
  current_timestamp
)

commit;


