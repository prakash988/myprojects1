/*
  Inserts car models

  (c) 2020 Baader Computer, Roman Kunovsky
*/

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_BRAND,
  ACTIVE,
  SORT_ORDER
)
values (
  32,
  '711',
  'SEAT Alhambra (711)',
  'S',
  0,
  130
);

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  CAR_BRAND,
  ACTIVE,
  SORT_ORDER
)
values (
  33,
  '5F8',
  'SEAT Leon ST (5F8)',
  'S',
  0,
  53
);

commit;