/*
  Inserts car models

  (c) 2020 Baader Computer, Roman Kunovsky
*/

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_BRAND,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  ACTIVE,
  SORT_ORDER)
values (
  69,
  'S',
  'KJG',
  'SEAT Ibiza PA',
  0,
  69);


insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_BRAND,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  ACTIVE,
  SORT_ORDER)
values (
  70,
  'S',
  'KJP',
  'SEAT Arona PA',
  0,
  70);
  
commit;
