/*
  Updates AUDI car models

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'A1 allstreet (GBH)'
where CAR_MODEL_ID = 2;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'R8 Coupé (4SP)'
where CAR_MODEL_ID = 40;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'TT Coupé (FVP)'
where CAR_MODEL_ID = 42;

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'TT Roadster (FVR)'
where CAR_MODEL_ID = 43;


commit;