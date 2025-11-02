/*
  Updates new car models

  (c) 2009 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL set CAR_MODEL_CODE = '6J8'
where CAR_MODEL_ID = 13;

update LCA_CAR_MODEL set CAR_MODEL_CODE = '710'
where CAR_MODEL_ID = 14;


insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  ACTIVE
)
values (
  1301,
  13,
  2010,
  1
);

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  ACTIVE
)
values (
  1401,
  14,
  2010,
  1
);

commit;