/*
  Updates data

  (c) 2014 Baader Computer, Roman Kunovsky

*/

begin transaction
go

/* New customer origins */

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active
)
values (
  203,
  2,
  '37',
  'Akquise durch KAM',
  1
)
go

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active
)
values (
  10203,
  102,
  '37',
  'Akquise durch KAM',
  1
)
go


/* Update of the postal address data for PEU and CIT dealers  */
update dsy_dealer
set street = 'Edmund-Rumpler-Str.', 
    street_number = '4', 
    city = 'Köln-Gremberghoven', 
    zip = '51149', 
    phone = null, 
    fax = null
where (mandant_id = 1 and dealer_number = '199800') or (mandant_id = 2 and dealer_number = '9998')
go


/* Behorde contract type is no longer active */
update lcu_contract_type
set active = 0
where contract_type_id = 13
go


commit
go
