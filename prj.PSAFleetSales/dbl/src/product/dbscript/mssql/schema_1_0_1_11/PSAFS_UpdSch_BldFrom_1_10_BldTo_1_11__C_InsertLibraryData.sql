/*
   Inserts library data
  
   (c) 2013 Baader Computer, Roman Kunovsky

*/


begin transaction

--- Dealer status ---
/*
insert into lsy_dealer_status (
  dealer_status_id,
  status_code,
  status_name
)
values (
  2,
  '0',
  'inactive'
);
*/

-- Customer classification --------------------------------

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  101,
  'A',
  'A-Kunde',
  2,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  102,
  'B',
  'B-Kunde',
  2,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  103,
  'C',
  'C-Kunde',
  2,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  104,
  'D',
  'D-Kunde',
  2,
  'K'
); 


update lcu_customer_classification
set customer_classification_name = 'A-Kunde'
where customer_classification_id = 1;

update lcu_customer_classification
set customer_classification_name = 'B-Kunde'
where customer_classification_id = 2;

update lcu_customer_classification
set customer_classification_name = 'C-Kunde'
where customer_classification_id = 3;

update lcu_customer_classification
set customer_classification_name = 'D-Kunde'
where customer_classification_id = 4;


commit
go