/*
  Updates the library data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_country
set external_country_code = country_name;

update lsy_currency
set external_currency_code = iso3_code;

update lsy_currency
set external_currency_code = 'Euro'
where iso3_code = 'EUR';

update lcu_customer_business_type
set external_customer_business_type_code = customer_business_type_code;


update lcu_customer_business_type
set customer_business_type_name = 'Total Long Term Rental'
where customer_business_type_code = 'Total Length Term Rental';

update lcu_customer_business_type
set customer_business_type_name = 'Long Term Rental'
where customer_business_type_code = 'Length Term Rental';


commit;




