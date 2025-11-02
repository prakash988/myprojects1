/*
  Inserts new test member

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into DCM_MEMBER (
  MEMBER_ID,
  USER_ID,
  IMAGE_ID,
  SIGNATURE,
  HOBBY_DESCRIPTION,
  EMAIL_NOTIFICATIOn_TYPE,
  MEMBER_NAME
)
values (
  99003,
  99003,
  null,
  null,
  null,
  'N',
  'Joe Black'
);


commit;