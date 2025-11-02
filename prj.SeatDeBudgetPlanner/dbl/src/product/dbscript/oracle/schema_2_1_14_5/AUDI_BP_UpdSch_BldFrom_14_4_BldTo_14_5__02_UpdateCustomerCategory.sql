/*
  Updates the customer category

  (c) 2023 Baader Computer, Roman Kunovsky
*/

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_CODE = 'Audi Mitfahrzeug'
where CUSTOMER_CATEGORY_CODE = 'Mietfahrzeug AUDI';

commit;
