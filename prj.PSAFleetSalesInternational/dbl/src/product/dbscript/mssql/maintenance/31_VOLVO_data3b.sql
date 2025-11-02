begin transaction
go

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
  43,
  'doerrbecker',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Axel',
  'Dörrbecker',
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
  223,
  43,
  8,
  3
);

insert into esy_sso_user (
  sso_user_id,
  user_ident,
  mandant_id,
  user_id,
  first_name,
  last_name,
  rrdi_number,
  active
) 
values (
  43,
  '43',
  3,
  43,
  'Axel',
  'Dörrbecker',
  '11111D',
  1
);


insert into dsy_dealer_person (
  dealer_person_id,
  dealer_id,
  first_name,
  last_name,
  active,
  sso_user_id
)
values (
  1033,
  2004,
  'Axel',
  'Dörrbecker',
  1,
  43
);


commit
go