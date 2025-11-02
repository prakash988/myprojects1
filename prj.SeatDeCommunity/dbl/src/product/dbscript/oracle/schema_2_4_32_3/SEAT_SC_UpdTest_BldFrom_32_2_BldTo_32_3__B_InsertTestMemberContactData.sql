/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106011,
  10601,
  10602,
  'A',
  10601,
  to_date('2016-11-01 10:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106021,
  10602,
  10601,
  'A',
  10601,
  to_date('2016-11-01 10:00:00', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106012,
  10601,
  10603,
  'O',
  10601,
  to_date('2016-11-03 13:30:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106031,
  10603,
  10601,
  'I',
  10601,
  to_date('2016-11-03 13:30:00', 'yyyy-mm-dd hh24:mi:ss')
);



insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106013,
  10601,
  10604,
  'I',
  10604,
  to_date('2016-11-04 13:30:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DCM_MEMBER_CONTACT (
  MEMBER_CONTACT_ID,
  MEMBER_ID,
  CONTACT_ID,
  CONTACT_STATE,
  CONTACT_STATE_CHANGED_BY,
  CONTACT_STATE_CHANGED_AT
)
values (
  106041,
  10604,
  10601,
  'O',
  10604,
  to_date('2016-11-03 13:30:00', 'yyyy-mm-dd hh24:mi:ss')
);


commit;
