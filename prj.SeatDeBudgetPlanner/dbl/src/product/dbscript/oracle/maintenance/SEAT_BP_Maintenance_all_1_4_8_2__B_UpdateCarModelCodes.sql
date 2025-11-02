/**
 * Updates car model codes
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

update LCA_CAR_MODEL
set CAR_MODEL_CODE = 'KF1'
where CAR_MODEL_ID = 15;

commit;
