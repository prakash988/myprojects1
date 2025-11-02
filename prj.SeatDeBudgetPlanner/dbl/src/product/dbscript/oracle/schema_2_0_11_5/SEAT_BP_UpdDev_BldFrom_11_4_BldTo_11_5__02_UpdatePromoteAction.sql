/*
  Update of the promote action test data

  (c) 2020 Baader Computer, Roman Kunovsky
*/

update DPA_PA_CAR_MODEL
set CAR_MODEL_ID = 3
where PA_CAR_MODEL_ID = 101;

update DPA_PA_CAR_MODEL
set CAR_MODEL_ID = 5
where PA_CAR_MODEL_ID = 102;

commit;

