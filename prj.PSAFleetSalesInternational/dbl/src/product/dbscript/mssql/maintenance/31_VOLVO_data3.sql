begin transaction
go

UPDATE lcu_contract_type SET contract_type_name='Fahrschulen' WHERE contract_type_id=204;

insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  mandant_id,
  region_id,
  is_kam_sales_area
)
values (
  2412,
  '120',
  '120',
  3,
  210,
  1  
);

UPDATE dsy_user SET login_name='a.ihl' WHERE user_id=36;

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  40,
  'd.assmann',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Daniela',
  'Assmann',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  41,
  'VOLVO_ADMIN',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'VOLVO',
  'ADMIN',
  1,
  1
);

insert into dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  visible,
  active
)
values (
  42,
  'h.behr',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Heinz',
  'Behr',
  1,
  1
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  220,
  40,
  3,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  221,
  41,
  1,
  3
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id
)
values (
  222,
  42,
  4,
  3
);

insert into dsy_user_sales_area (
  user_sales_area_id,
  user_id,
  sales_area_id,
  mandant_id,
  responsibility_type
)
values (
  220,
  42,
  2412,
  3,
  'K'
);

/* Contact category */

insert into dco_contact_category (
contact_category_id
,mandant_id
,contact_category_code
,contact_category_name
,is_dealer_category
,is_customer_category
)
select contact_category_id + 200, 3,contact_category_code, contact_category_name, is_dealer_category, is_customer_category
from dco_contact_category
where mandant_id = 1;


/* Dealer person */

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  101,
  2001,
  'Adam',
  'Bernstein',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  102,
  2002,
  'Thomas',
  'Jonke',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  103,
  2003,
  'David',
  'Welser',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  104,
  2004,
  'Erich',
  'Rosenblatt',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  105,
  2005,
  'Roland',
  'Hagmann',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  106,
  2006,
  'Erhart',
  'Staffel',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  107,
  2008,
  'Werner',
  'Riess',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  108,
  2009,
  'Janik',
  'Engel',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  109,
  2010,
  'Hanns',
  'Seck',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  110,
  2011,
  'Rolf',
  'Herber',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  111,
  2012,
  'Woldemar',
  'Heisenberg',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  112,
  2013,
  'Nils',
  'Kringel',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  113,
  2014,
  'Sabine',
  'Steinhauer',
  1
);

insert into dsy_dealer_person (
       dealer_person_id
      ,dealer_id
      ,first_name
      ,last_name
      ,active
)
values (
  114,
  2015,
  'Frieda',
  'Pruefer',
  1
);

commit
go