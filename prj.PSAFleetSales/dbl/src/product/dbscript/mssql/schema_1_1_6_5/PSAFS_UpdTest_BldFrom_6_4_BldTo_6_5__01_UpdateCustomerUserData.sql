/*
  Updates test data

  (c) 2018 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dcu_customer_user
set is_consent_to_personal_data_processing_given = 1, 
    consent_to_personal_data_processing_given_by = user_id, 
	consent_to_personal_data_processing_given_at = first_login_date
where first_login_date is not null;

commit;

