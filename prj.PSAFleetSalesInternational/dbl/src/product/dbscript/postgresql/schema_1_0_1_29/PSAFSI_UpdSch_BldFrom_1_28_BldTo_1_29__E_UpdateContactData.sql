/*
  Updates the contact data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dco_contact
set contact_category_id = mod(contact_category_id, 100);

update dco_contact_category
set market_id = 3
where contact_category_id between 101 and 199;

update dco_contact_category
set market_id = 4
where contact_category_id between 201 and 299;

insert into dco_contact_category (
  contact_category_id,
  market_id,
  contact_category_code,	
  contact_category_name,
  is_dealer_category,
  is_customer_category	
)
select  
  contact_category_id + 500,
  5,
  replace(contact_category_code, '_1', '_5'),
  contact_category_name,
  is_dealer_category,
  is_customer_category	
from dco_contact_category
where market_id = 2;

update dco_contact_category
set contact_category_name = 'Acquisition'
where market_id <> 2 and contact_category_name = 'Akquise'; 

update dco_contact_category
set contact_category_name = 'Consulting'
where market_id <> 2 and contact_category_name = 'Beratung'; 

update dco_contact_category
set contact_category_name = 'Support'
where market_id <> 2 and contact_category_name = 'Betreuung'; 

update dco_contact_category
set contact_category_name = 'Car handover'
where market_id <> 2 and contact_category_name = 'Fahrzeugübergabe'; 

update dco_contact_category
set contact_category_name = 'Sales contract'
where market_id <> 2 and contact_category_name = 'Kaufvertrag'; 

update dco_contact_category
set contact_category_name = 'Follow-up'
where market_id <> 2 and contact_category_name = 'Nachfassen'; 

update dco_contact_category
set contact_category_name = 'Test drive'
where market_id <> 2 and contact_category_name = 'Probefahrt'; 

update dco_contact_category
set contact_category_name = 'Appointment'
where market_id <> 2 and contact_category_name = 'Terminvereinbarung'; 

update dco_contact_category
set contact_category_name = 'Resubmission'
where market_id <> 2 and contact_category_name = 'Wiedervorlage'; 

update dco_contact_category
set contact_category_name = 'Customer visit'
where market_id <> 2 and contact_category_name = 'Kundenbesuch'; 

update dco_contact_category
set contact_category_name = 'Event'
where market_id <> 2 and contact_category_name = 'Veranstaltung'; 

update dco_contact_category
set contact_category_name = 'Others'
where market_id <> 2 and contact_category_name = 'Sonstiges'; 

commit;