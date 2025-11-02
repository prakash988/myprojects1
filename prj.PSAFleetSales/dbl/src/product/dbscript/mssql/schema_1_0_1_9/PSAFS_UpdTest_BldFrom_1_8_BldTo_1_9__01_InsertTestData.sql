/*
  Inserts test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- users --------------------------------

insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  4,
  'TEKEDERELI',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Saban',
  'Tekedereli',
  'saban.tekedereli@mpsa.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  40,
  4,
  2,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  41,
  4,
  2,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  5,
  'ASSMANN',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Daniela',
  'Assmann',
  'daniela.assmann@mpsa.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  50,
  5,
  3,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  51,
  5,
  3,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  6,
  'BINNER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Florian',
  'Binner',
  'florian.binner@peugeot.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  60,
  6,
  3,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  7,
  'MANNS',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Mario',
  'Manns',
  'mario.manns@mpsa.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  70,
  7,
  11,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  71,
  7,
  11,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 



insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  8,
  'TASSNER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Mike',
  'Tassner',
  'mike.tassner@mpsa.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  80,
  8,
  4,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  81,
  8,
  4,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 



insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  9,
  'KNOBLOCH',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Dan',
  'Knobloch',
  'dan.knobloch@citroen.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  90,
  9,
  4,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  10,
  'PFEIFFER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Sabine',
  'Pfeiffer',
  'sabine.pfeiffer@peugeot.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  100,
  10,
  4,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  11,
  'ZIMMER',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Karl',
  'Zimmer',
  'karl.zimmer@citroen.com',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  110,
  11,
  5,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  12,
  'KOPAL',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Ute',
  'Kopal',
  null,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  120,
  12,
  9,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 

update dsy_dealer_person 
set user_id = 12
where dealer_person_id = 12;


insert dsy_user (
  user_id,
  login_name,
  password,
  first_name,
  last_name,
  email,
  visible,
  create_date,
  change_date
)
values (
  13,
  'SCHIEWALD',
  '356a192b7913b04c54574d18c28d46e6395428ab',
  'Uwe',
  'Schiwald',
  null,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  mandant_id,
  create_date,
  change_date
)
values (
  130,
  13,
  12,
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
); 



commit;

