BEGIN TRANSACTION;

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_customer_category,
  is_dealer_category,
  create_date,
  change_date
)
values (
  13,
  'V1',
  'Veranstaltung',
  1,
  1,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_customer_category,
  is_dealer_category,
  create_date,
  change_date
)
values (
  113,
  'V1',
  'Veranstaltung',
  2,
  1,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


COMMIT;