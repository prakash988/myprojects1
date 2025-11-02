/*
  Updates the car model set 2023

  (c) 2023 Baader Computer, Roman Kunovsky
*/

/* Add missing models */

insert into LCA_CAR_MODEL (CAR_MODEL_ID,CAR_MODEL_CODE,CAR_MODEL_NAME,CAR_BRAND,ACTIVE,SORT_ORDER) select S_LCA_CAR_MODEL.nextVal,'4MQ','Q7 (4MQ)','A',1,(select max(sort_order)+1 from lca_car_model) from dual where not exists (select car_model_id from lca_car_model where car_model_code='4MQ' and car_brand='A');
insert into LCA_CAR_MODEL (CAR_MODEL_ID,CAR_MODEL_CODE,CAR_MODEL_NAME,CAR_BRAND,ACTIVE,SORT_ORDER) select S_LCA_CAR_MODEL.nextVal,'4MT','Q8 (4MT)','A',1,(select max(sort_order)+1 from lca_car_model) from dual where not exists (select car_model_id from lca_car_model where car_model_code='4MT' and car_brand='A');


/* Add models to modelset */

insert into LCA_CAR_MODEL_CONTEXT(CAR_MODEL_CONTEXT_ID, CAR_MODEL_ID, ACTIVE, SORT_ORDER, CAR_MODEL_SET_ID) 
select 
  3048,
  car_model_id,
  1,
  (select SORT_ORDER from LCA_CAR_MODEL_CONTEXT where CAR_MODEL_SET_ID = 3 and CAR_MODEL_ID in (select CAR_MODEL_ID from LCA_CAR_MODEL where car_model_code='4MG' and car_brand='A')) + 5,
  3 
from lca_car_model where car_model_code='4MQ' and car_brand='A';

insert into LCA_CAR_MODEL_CONTEXT(CAR_MODEL_CONTEXT_ID, CAR_MODEL_ID, ACTIVE, SORT_ORDER, CAR_MODEL_SET_ID) 
select 
  3049,
  car_model_id,
  1,
  (select SORT_ORDER from LCA_CAR_MODEL_CONTEXT where CAR_MODEL_SET_ID = 3 and CAR_MODEL_ID in (select CAR_MODEL_ID from LCA_CAR_MODEL where car_model_code='4MN' and car_brand='A')) + 5,
  3 
from lca_car_model where car_model_code='4MT' and car_brand='A';

commit;
