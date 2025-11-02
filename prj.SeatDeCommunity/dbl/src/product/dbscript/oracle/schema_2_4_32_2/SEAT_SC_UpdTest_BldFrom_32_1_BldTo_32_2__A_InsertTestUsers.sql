/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

delete from DSY_USER_SESSION
where exists (select 1 from DSY_USER u where DSY_USER_SESSION.USER_ID = u.USER_ID and u.PORTAL_USER_ID = 99001);

delete from DSY_USER_ROLE
where exists (select 1 from DSY_USER u where DSY_USER_ROLE.USER_ID = u.USER_ID and u.PORTAL_USER_ID = 99001);

delete from DCM_MEMBER
where exists (select 1 from DSY_USER u where DCM_MEMBER.USER_ID = u.USER_ID and u.PORTAL_USER_ID = 99001);

delete from DSY_USER
where PORTAL_USER_ID = 99001;



insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME,
  DEALER_NUMBER,
  ACTIVE
)
values (
  99001,
  99001,
  'BROWN',
  'Markus',
  'Brown',
  'SEAT',
  1
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  990011,
  99001,
  1
);

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  99001,
  99001,
  null
);


update DSY_USER
set DEALER_NUMBER = '42153'
where USER_ID in (10601, 10602, 10603, 10604, 10605);


insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  106011,
  10601,
  7
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  106021,
  10602,
  7
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  106031,
  10603,
  7
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  106041,
  10604,
  7
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  106051,
  10605,
  7
);


insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  10601,
  10601,
  null
);

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  10602,
  10602,
  null
);

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  10603,
  10603,
  null
);

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  10604,
  10604,
  null
);

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID
)
values (
  10605,
  10605,
  null
);


commit;