/*
  Updates the car models

  (c) 2023 Baader Computer, Roman Kunovsky
*/

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Q8 e-tron (GEG)'
where CAR_BRAND = 'A' and CAR_MODEL_CODE = 'GEG';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Q8 e-tron Sportback (GET)'
where CAR_BRAND = 'A' and CAR_MODEL_CODE = 'GET';

commit;

