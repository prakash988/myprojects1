/*
  Updates car models

  (c) 2020 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Mii (KF1)' where CAR_MODEL_CODE = 'KF1' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Mii electric (KE1)' where CAR_MODEL_CODE = 'KE1' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Ibiza (KJ1)' where CAR_MODEL_CODE = 'KJ1' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Arona (KJ7)' where CAR_MODEL_CODE = 'KJ7' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Leon (5F1)' where CAR_MODEL_CODE = '5F1' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Leon NF (KL1)' where CAR_MODEL_CODE = 'KL1' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Leon ST (5F8)' where CAR_MODEL_CODE = '5F8' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Leon ST NF (KL8)' where CAR_MODEL_CODE = 'KL8' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT EL-BORN (K11)' where CAR_MODEL_CODE = 'K11' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Ateca (KH7)' where CAR_MODEL_CODE = 'KH7' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT ATECA PA (KHP)' where CAR_MODEL_CODE = 'KHP' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Tarraco (KN2)' where CAR_MODEL_CODE = 'KN2' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'SEAT Alhambra (711)' where CAR_MODEL_CODE = '711' and CAR_BRAND = 'S';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA Leon (5F1)' where CAR_MODEL_CODE = '5F1' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA Leon NF (KL1)' where CAR_MODEL_CODE = 'KL1' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA Leon ST (5F8)' where CAR_MODEL_CODE = '5F8' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA Leon ST NF (KL8)' where CAR_MODEL_CODE = 'KL8' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA FORMENTOR (KM7)' where CAR_MODEL_CODE = 'KM7' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA ATECA (KH7)' where CAR_MODEL_CODE = 'KH7' and CAR_BRAND = 'C';
update LCA_CAR_MODEL set CAR_MODEL_NAME = 'CUPRA ATECA PA (KHP)' where CAR_MODEL_CODE = 'KHP' and CAR_BRAND = 'C';

insert into LCA_CAR_MODEL (
  CAR_MODEL_ID,
  CAR_BRAND,
  CAR_MODEL_CODE,
  CAR_MODEL_NAME,
  ACTIVE,
  SORT_ORDER)
values (
  68,
  'C',
  'K11',
  'CUPRA EL-BORN',
  0,
  68);
  
commit;
