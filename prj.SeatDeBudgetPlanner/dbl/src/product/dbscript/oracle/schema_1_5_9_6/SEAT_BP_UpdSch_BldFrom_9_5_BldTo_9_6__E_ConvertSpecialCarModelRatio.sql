/*
  Converts special car model ratio

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LPL_SPECIAL_CAR_MODEL_RATIO
set CUSTOMER_CATEGORY_ID = 70
where CUSTOMER_CATEGORY_ID = 1;

update LPL_SPECIAL_CAR_MODEL_RATIO
set CUSTOMER_CATEGORY_ID = 71
where CUSTOMER_CATEGORY_ID = 63;

delete from LPL_SPECIAL_CM_RATIO_ITEM i
where exists (select 1 from LPL_SPECIAL_CAR_MODEL_RATIO r where r.SPECIAL_CAR_MODEL_RATIO_ID = i.SPECIAL_CAR_MODEL_RATIO_ID and r.CUSTOMER_CATEGORY_ID not in (70, 71));

delete from LPL_SPECIAL_CAR_MODEL_RATIO r 
where r.CUSTOMER_CATEGORY_ID not in (70, 71);

commit;