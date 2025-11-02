/*
  Update the contact categories

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 1, 2, 'A1_1', 'Akquise',	false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 1);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 2, 2, 'B1_1', 'Beratung', false,	true
where not exists (select 1 from dco_contact_category where contact_category_id = 2);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 3, 2, 'B2_1', 'Betreuung', true,	true
where not exists (select 1 from dco_contact_category where contact_category_id = 3);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 4, 2, 'F1_1', 'Fahrzeugübergabe', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 4);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 5, 2, 'K1_1', 'Kaufvertrag', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 5);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 6, 2, 'N1_1', 'Nachfassen', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 6);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 7, 2, 'P1_1', 'Probefahrt', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 7);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 8, 2, 'S1_1', 'Service', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 8);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 9, 2, 'T1_1', 'Terminvereinbarung', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 9);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 10, 2, 'W1_1', 'Wiedervorlage', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 10);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 11, 2, 'C1_1', 'Coaching', true, false
where not exists (select 1 from dco_contact_category where contact_category_id = 11);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 12, 2, 'K2_1', 'Kundenbesuch', true, false
where not exists (select 1 from dco_contact_category where contact_category_id = 12);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 13, 2, 'V1_1', 'Veranstaltung', false, true
where not exists (select 1 from dco_contact_category where contact_category_id = 13);

insert into dco_contact_category (
  contact_category_id, market_id, contact_category_code, contact_category_name, is_dealer_category, is_customer_category 
)
select 91, 2, 'S_1', 'Sonstiges', true, true
where not exists (select 1 from dco_contact_category where contact_category_id = 91);


insert into dco_contact_category (
  contact_category_id,
  market_id,
  contact_category_code,	
  contact_category_name,
  is_dealer_category,
  is_customer_category	
)
select  
  contact_category_id + 100,
  3,
  replace(contact_category_code, '_1', '_2'),
  contact_category_name,
  is_dealer_category,
  is_customer_category	
from dco_contact_category
where market_id = 2 and not exists (select 1 from dco_contact_category cc where cc.contact_category_id = dco_contact_category.contact_category_id + 100);


insert into dco_contact_category (
  contact_category_id,
  market_id,
  contact_category_code,	
  contact_category_name,
  is_dealer_category,
  is_customer_category	
)
select  
  contact_category_id + 200,
  4,
  replace(contact_category_code, '_1', '_3'),
  contact_category_name,
  is_dealer_category,
  is_customer_category	
from dco_contact_category
where market_id = 2 and not exists (select 1 from dco_contact_category cc where cc.contact_category_id = dco_contact_category.contact_category_id + 200);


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
where market_id = 2 and not exists (select 1 from dco_contact_category cc where cc.contact_category_id = dco_contact_category.contact_category_id + 500);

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

