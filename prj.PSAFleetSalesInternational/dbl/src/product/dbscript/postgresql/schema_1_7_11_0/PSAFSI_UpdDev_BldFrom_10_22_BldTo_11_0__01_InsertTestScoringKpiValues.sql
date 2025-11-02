begin transaction;
 
 -- Insert data into dpr_scoring_kpi
insert into dpr_scoring_kpi (
  scoring_kpi_id,
  market_id,
  scoring_kpi_type,
  current_scoring_kpi_version_id,
  created_by,
  created_at,
  changed_by,
  changed_at,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  1,
  2,
  'CP',
  null,
  1,
  '2020-10-22 22:54:41.838',
  1,
  '2022-10-10 23:15:40.215',
  null,
  null,
  null,
  null
),
(
  2,
  2,
  'BP',
  null,
  1,
  '2020-11-24 21:52:20.865',
  1,
  '2022-10-10 23:15:40.215',
  null,
  null,
  null,
  null
);
 
 -- Insert data into dpr_scoring_kpi_version
insert into dpr_scoring_kpi_version (
  scoring_kpi_version_id,
  scoring_kpi_id,
  created_by,
  created_at,
  changed_by,
  changed_at,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  11,
  1,
  1,
  '2020-10-22 22:54:41.838',
  1,
  '2022-10-10 23:15:40.215',
  null,
  null,
  null,
  null
),
(
  12,
  1,
  1,
  '2020-11-24 21:52:20.865',
  1,
  '2022-10-10 23:15:40.215',
  null,
  null,
  null,
  null
),
(
  21,
  2,
  1,
  '2020-11-24 21:52:20.913',
  1,
  '2022-10-10 23:15:40.215',
  null,
  null,
  null,
  null
),
(
  22,
  2,
  1,
  '2020-11-25 21:42:30.812',
  1,
  '2022-10-11 12:15:40.243',
  null,
  null,
  null,
  null
);
 -- Insert data into dpr_scoring_kpi_point
insert into dpr_scoring_kpi_point (
  scoring_kpi_point_id,
  scoring_kpi_version_id,
  volume_from,
  volume_to,
  points,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  111,
  11,
  0,
  41,
  50,
  '2021-10-22 20:50:48.531',
  null,
  null,
  null
),
(
  112,
  11,
  42,
  73,
  75,
  '2021-10-23 18:51:47.435',
  null,
  null,
  null
),
(
  121,
  12,
  74,
  98,
  77,
  '2021-10-24 10:51:30.768',
  null,
  null,
  null
),
(
  122,
  12,
  99,
  118,
  78,
  '2021-10-25 11:21:44.523',
  null,
  null,
  null
),
(
  123,
  12,
  119,
  140,
  79,
  '2021-10-26 15:11:34.414',
  null,
  null,
  null
),
(
  211,
  21,
  141,
  162,
  77,
  '2021-10-27 16:12:14.114',
  null,
  null,
  null
),
(
  212,
  21,
  163,
  184,
  81,
  '2021-10-28 09:11:10.102',
  null,
  null,
  null
),
(
  213,
  21,
  184,
  200,
  83,
  '2021-10-29 10:23:17.142',
  null,
  null,
  null
),
(
  221,
  22,
  200,
  221,
  85,
  '2021-11-01 06:00:24.111',
  null,
  null,
  null
),
(
  222,
  22,
  221,
  248,
  85,
  '2021-11-15 19:15:14.234',
  null,
  null,
  null
);

-- update statements for dpr_scoring_kpi
update dpr_scoring_kpi
set
  current_scoring_kpi_version_id = 11
where
  scoring_kpi_id = 1;
 
 -- update statements for dpr_scoring_kpi
update dpr_scoring_kpi
set
  current_scoring_kpi_version_id = 22
where
  scoring_kpi_id = 2;
 
commit;
