/*
  Inserts the activities

  (c) 2019 Baader Computer, Simon Kohout
*/
insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  10,
  'G',
  99001,
  to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
insert into DCM_GALLERY_MEDIA_ACTIVITY(activity_id,gallery_media_id) values (10,101);

insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  11,
  'G',
  10601,
  to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
insert into DCM_GALLERY_MEDIA_ACTIVITY(activity_id,gallery_media_id) values (11,102);

insert into DCM_ACTIVITY (
  ACTIVITY_ID,
  ACTIVITY_TYPE,
  ACTIVITY_BY,
  ACTIVITY_AT,
  ACTIVITY_DESCRIPTION
)
values (
  12,
  'G',
  99001,
  to_date('2019-04-02 13:15:00', 'yyyy-mm-dd hh24:mi:ss'),
  null
);
insert into DCM_GALLERY_MEDIA_ACTIVITY(activity_id,gallery_media_id) values (12,201);

commit;