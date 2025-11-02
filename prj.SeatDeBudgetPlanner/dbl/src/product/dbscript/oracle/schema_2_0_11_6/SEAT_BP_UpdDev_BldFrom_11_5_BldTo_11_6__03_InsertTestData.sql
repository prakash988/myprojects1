/*
  Inserts of the test data

  (c) 2020 Baader Computer, Roman Kunovsky
*/

insert into DPA_PROMOTE_ACTION (
  PROMOTE_ACTION_ID,
  PROMOTE_ACTION_CODE,
  PROMOTE_ACTION_NAME,
  PLANNING_YEAR_ID,
  PROMOTE_ACTION_TYPE_ID,
  DATA_SOURCE_TYPE,
  SALES_TYPE,
  CURRENT_PA_VERSION_ID,
  CREATED_BY,
  CREATED_AT,
  CHANGED_BY,
  CHANGED_AT
)
values (
  5,
  '2019-0005',
  'Test action #5',
  19,
  41,
  null,
  null,
  null,
  1,
  to_date('2019-09-01 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  1,
  to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DPA_PROMOTE_ACTION_VERSION (
  PROMOTE_ACTION_VERSION_ID,
  PROMOTE_ACTION_ID,
  VERSION_NUMBER,
  VALID_SINCE,
  VALID_UNTIL,
  VOLUME_BASIS_VERSION_ID,
  PROMOTE_ACTION_VERSION_STATE,
  STATE_CHANGED_BY,
  STATE_CHANGED_AT,
  PUBLISHED_BY,
  PUBLISHED_AT
)
values (
  51,
  5,
  1,
  to_date('2019-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2019-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  'N',
  1,
  to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  null
);

update DPA_PROMOTE_ACTION
set CURRENT_PA_VERSION_ID = 51
where PROMOTE_ACTION_ID = 5;

insert into DPA_PROMOTE_ACTION_SECTION (
  PROMOTE_ACTION_SECTION_ID,
  PROMOTE_ACTION_VERSION_ID,
  PROMOTE_ACTION_SECTION_TYPE,
  PROMOTE_ACTION_SECTION_STATE,
  STATE_CHANGED_BY,
  STATE_CHANGED_AT,
  PLANNED_BUDGET,
  PLANNED_VOLUME_VALUE
)
values (
  511,
  51,
  'B',
  'F',
  1,
  to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  45000,
  1400
);

insert into DPA_PROMOTE_ACTION_SECTION (
  PROMOTE_ACTION_SECTION_ID,
  PROMOTE_ACTION_VERSION_ID,
  PROMOTE_ACTION_SECTION_TYPE,
  PROMOTE_ACTION_SECTION_STATE,
  STATE_CHANGED_BY,
  STATE_CHANGED_AT,
  PLANNED_BUDGET,
  PLANNED_VOLUME_VALUE
)
values (
  512,
  51,
  'T',
  'F',
  1,
  to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  null,
  null
);


insert into DPA_PA_SECTION_APPROVAL (
  PA_SECTION_APPROVAL_ID,
  PROMOTE_ACTION_SECTION_ID,
  USER_ROLE_DEF_ID,
  APPROVAL_STATE,
  CHANGED_BY,
  CHANGED_AT,
  APPROVED_IN_VERSION_ID,
  SORT_ORDER
)
select 
  511*100 + MOD(PAP_APPROVAL_USER_ROLE_ID, 100),
  511,
  USER_ROLE_DEF_ID,
  'A',
  1,
  to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  51,
  SORT_ORDER
from LPA_PAP_APPROVAL_USER_ROLE
where PROMOTE_ACTION_PARAMETER_ID = 1;


insert into DPA_PA_SECTION_APPROVAL (
  PA_SECTION_APPROVAL_ID,
  PROMOTE_ACTION_SECTION_ID,
  USER_ROLE_DEF_ID,
  APPROVAL_STATE,
  CHANGED_BY,
  CHANGED_AT,
  APPROVED_IN_VERSION_ID,
  SORT_ORDER
)
select 
  512*100 + MOD(PAP_APPROVAL_USER_ROLE_ID, 100),
  512,
  USER_ROLE_DEF_ID,
  case when USER_ROLE_DEF_ID in (8, 9) then 'P' else 'A' end,
  case when USER_ROLE_DEF_ID in (8, 9) then null else 1 end,
  case when USER_ROLE_DEF_ID in (8, 9) then null else to_date('2019-09-05 10:00:00', 'yyyy-mm-dd hh24:mi:ss') end,
  case when USER_ROLE_DEF_ID in (8, 9) then null else 51 end,
  SORT_ORDER
from LPA_PAP_APPROVAL_USER_ROLE
where PROMOTE_ACTION_PARAMETER_ID = 2;


insert into DRE_RESOURCE_DATA (
  RESOURCE_DATA_ID,
  BIN_RESOURCE_DATA,
  TEXT_RESOURCE_DATA,
  RESOURCE_DATA_FORMAT_TYPE,
  DATA_SIZE,
  STORED_DATA_SIZE
)
values (
  3,
  utl_raw.cast_to_raw('test'),
  null,
  'A_BIN',
  4,
  4
);

insert into DRE_DOCUMENT (
  DOCUMENT_ID,
  NAME,
  FILE_NAME,
  RESOURCE_DATA_ID,
  TEMPORAL
)
values (
  3,
  'Promote action #5 doc',
  'pdf',
  1,
  0
);


insert into DRE_RESOURCE_DATA (
  RESOURCE_DATA_ID,
  BIN_RESOURCE_DATA,
  TEXT_RESOURCE_DATA,
  RESOURCE_DATA_FORMAT_TYPE,
  DATA_SIZE,
  STORED_DATA_SIZE
)
values (
  4,
  utl_raw.cast_to_raw('test'),
  null,
  'A_BIN',
  4,
  4
);

insert into DRE_DOCUMENT (
  DOCUMENT_ID,
  NAME,
  FILE_NAME,
  RESOURCE_DATA_ID,
  TEMPORAL
)
values (
  4,
  'Promote action #5 internal',
  'pdf',
  4,
  0
);


insert into DPA_PA_SECTION_DOCUMENT (
  PA_SECTION_DOCUMENT_ID,
  PROMOTE_ACTION_SECTION_ID,
  DOCUMENT_ID,
  DOCUMENT_TYPE,
  CHANGED_BY,
  CHANGED_AT
)
values (
  5121,
  512,
  3,
  'D',
  1,
  to_date('2019-09-04 10:00:00', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DPA_PA_SECTION_DOCUMENT (
  PA_SECTION_DOCUMENT_ID,
  PROMOTE_ACTION_SECTION_ID,
  DOCUMENT_ID,
  DOCUMENT_TYPE,
  CHANGED_BY,
  CHANGED_AT
)
values (
  5122,
  512,
  4,
  'I',
  1,
  to_date('2019-09-04 10:00:00', 'yyyy-mm-dd hh24:mi:ss')
);



insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME)
values (
  8,
  208,
  'SCHWARTZ',
  'Petr',
  'Schwartz'
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  81,
  8,
  8
);

insert into DSY_USER (
  USER_ID,
  PORTAL_USER_ID,
  LOGIN_NAME,
  FIRST_NAME,
  LAST_NAME)
values (
  9,
  209,
  'NOVAK',
  'Michael',
  'Novak'
);

insert into DSY_USER_ROLE (
  USER_ROLE_ID,
  USER_ID,
  USER_ROLE_DEF_ID
)
values (
  91,
  9,
  9
);

commit;
