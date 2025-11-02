/*
  Inserts of the test user data

  (c) 2020 Baader Computer, Vojtech Foret
*/


insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           10,
           210,
           'BRAUER',
           'Elias',
           'Brauer'
       );
insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           101,
           10,
           10
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           11,
           211,
           'HEINS',
           'Yannick',
           'Heins'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           111,
           11,
           11
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           12,
           212,
           'BUCHTEL',
           'Konstantin',
           'Buchtel'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           121,
           12,
           12
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           13,
           213,
           'HINRICHS',
           'Wolfgang',
           'Hinrichs'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           131,
           13,
           13
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           14,
           214,
           'PREIS',
           'Eggert',
           'Preis'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           141,
           14,
           14
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           15,
           215,
           'SCHWEINSTEIGER',
           'Bastian',
           'Schweinsteiger'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           151,
           15,
           15
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           16,
           216,
           'STOLTENBERG',
           'Simon',
           'Stoltenberg'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           161,
           16,
           16
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           17,
           217,
           'DRACHE',
           'Julius',
           'Drache'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           171,
           17,
           17
       );
insert into DSY_USER (
    USER_ID,
    PORTAL_USER_ID,
    LOGIN_NAME,
    FIRST_NAME,
    LAST_NAME)
values (
           18,
           218,
           'LAUBE',
           'Egon',
           'Laube'
       );

insert into DSY_USER_ROLE (
    USER_ROLE_ID,
    USER_ID,
    USER_ROLE_DEF_ID
)
values (
           181,
           18,
           18
       );
       
commit;       