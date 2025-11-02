/*
  Updates the car model set 2023

  (c) 2022 Baader Computer, Roman Kunovsky
*/

/* Add missing models */

insert into LCA_CAR_MODEL (CAR_MODEL_ID,CAR_MODEL_CODE,CAR_MODEL_NAME,CAR_BRAND,ACTIVE,SORT_ORDER) select S_LCA_CAR_MODEL.nextVal,'GEG','Q8 e-tron (GEG)','A',1,(select max(sort_order)+1 from lca_car_model) from dual where not exists (select car_model_id from lca_car_model where car_model_code='GEG' and car_brand='A');
insert into LCA_CAR_MODEL (CAR_MODEL_ID,CAR_MODEL_CODE,CAR_MODEL_NAME,CAR_BRAND,ACTIVE,SORT_ORDER) select S_LCA_CAR_MODEL.nextVal,'GET','Q8 e-tron Sportback (GET)','A',1,(select max(sort_order)+1 from lca_car_model) from dual where not exists (select car_model_id from lca_car_model where car_model_code='GET' and car_brand='A');


/* Add models to modelset */

insert into LCA_CAR_MODEL_CONTEXT(CAR_MODEL_CONTEXT_ID, CAR_MODEL_ID, ACTIVE, SORT_ORDER, CAR_MODEL_SET_ID) 
select 
  3046,
  car_model_id,
  1,
  (select SORT_ORDER from LCA_CAR_MODEL_CONTEXT where CAR_MODEL_SET_ID = 3 and CAR_MODEL_ID in (select CAR_MODEL_ID from LCA_CAR_MODEL where car_model_code='GEA' and car_brand='A')) + 2,
  3 
from lca_car_model where car_model_code='GEG' and car_brand='A';

insert into LCA_CAR_MODEL_CONTEXT(CAR_MODEL_CONTEXT_ID, CAR_MODEL_ID, ACTIVE, SORT_ORDER, CAR_MODEL_SET_ID) 
select 
  3047,
  car_model_id,
  1,
  (select SORT_ORDER from LCA_CAR_MODEL_CONTEXT where CAR_MODEL_SET_ID = 3 and CAR_MODEL_ID in (select CAR_MODEL_ID from LCA_CAR_MODEL where car_model_code='GEA' and car_brand='A')) + 4,
  3 
from lca_car_model where car_model_code='GET' and car_brand='A';

commit;

