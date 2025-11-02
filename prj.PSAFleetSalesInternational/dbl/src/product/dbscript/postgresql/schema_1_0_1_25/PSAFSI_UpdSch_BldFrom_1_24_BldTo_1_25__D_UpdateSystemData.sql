/*
  Updates the customer library data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lcu_customer_business_type
set customer_business_type_code = 'Global Key Account',
    customer_business_type_name = 'Global Key Account',
	external_customer_business_type_code = 'Global Key Account'
where customer_business_type_id = 101;

update lcu_customer_business_type
set customer_business_type_code = 'Global Long Term Rental',
    customer_business_type_name = 'Global Long Term Rental',
	external_customer_business_type_code = 'Global Long Term Rental'
where customer_business_type_id = 102;

update lcu_customer_business_type
set customer_business_type_code = 'Global Prescriber',
    customer_business_type_name = 'Global Prescriber',
	external_customer_business_type_code = 'Global Prescriber'
where customer_business_type_id = 103;

update lcu_customer_business_type
set customer_business_type_code = 'Global Short Term Rental',
    customer_business_type_name = 'Global Short Term Rental',
	external_customer_business_type_code = 'Global Short Term Rental'
where customer_business_type_id = 104;

update lcu_customer_business_type
set customer_business_type_code = 'Long Term Rental',
    customer_business_type_name = 'Long Term Rental',
	external_customer_business_type_code = 'Long Term Rental'
where customer_business_type_id = 202;

update lcu_customer_business_type
set customer_business_type_code = 'Short Term Rental',
    customer_business_type_name = 'Short Term Rental',
	external_customer_business_type_code = 'Short Term Rental'
where customer_business_type_id = 204;

update lcu_customer_business_type
set customer_business_type_code = 'Local Account',
    customer_business_type_name = 'Local Account',
	external_customer_business_type_code = 'Local Account'
where customer_business_type_id = 301;

update lcu_customer_business_type
set customer_business_type_code = 'Local Prescriber',
    customer_business_type_name = 'Local Prescriber',
	external_customer_business_type_code = 'Local Prescriber'
where customer_business_type_id = 303;

update lcu_customer_business_type
set customer_business_type_code = 'Local Short Term Rental',
    customer_business_type_name = 'Local Short Term Rental',
	external_customer_business_type_code = 'Local Short Term Rental'
where customer_business_type_id = 304;

commit;
