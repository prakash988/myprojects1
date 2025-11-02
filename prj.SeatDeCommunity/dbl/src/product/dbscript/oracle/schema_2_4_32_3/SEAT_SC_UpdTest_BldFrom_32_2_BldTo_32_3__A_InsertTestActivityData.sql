/*
  Alter objects

  (c) 2016 Baader Computer, Roman Kunovsky
*/

insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  1,
  'M',
  99001,
  to_date('2016-10-01 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  1,
  99001
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  2,
  'M',
  10601,
  to_date('2016-10-01 11:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  2,
  10601
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  3,
  'M',
  10602,
  to_date('2016-10-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  3,
  10602
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  4,
  'M',
  10603,
  to_date('2016-10-01 12:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  4,
  10603
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  5,
  'M',
  10604,
  to_date('2016-10-01 12:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  5,
  10604
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  6,
  'M',
  10605,
  to_date('2016-10-02 13:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_MEMBER_ACTIVITY (
  ACTIVITY_ID,
  MEMBER_ID
)
values (
  6,
  10605
);



insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  7,
  'A',
  99001,
  to_date('2016-10-01 16:15:01', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_FTA_ACTIVITY (
  ACTIVITY_ID,
  FORUM_TOPIC_ARTICLE_ID
)
values (
  7,
  2111
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  8,
  'R',
  10601,
  to_date('2016-10-02 09:45:01', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_FTA_ACTIVITY (
  ACTIVITY_ID,
  FORUM_TOPIC_ARTICLE_ID
)
values (
  8,
  2112
);


insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  9,
  'R',
  10602,
  to_date('2016-10-04 11:22:30', 'yyyy-mm-dd hh24:mi:ss'),
  null
);

insert into DCM_FTA_ACTIVITY (
  ACTIVITY_ID,
  FORUM_TOPIC_ARTICLE_ID
)
values (
  9,
  2113
);

commit;
