/*
  Imported FCA models fix

  (c) 2023 Baader Computer, Simon Kohout

*/

begin transaction;

delete from 
  lca_car_model_attribute 
where 
  attribute_type not in ('L', 'U', 'X', 'Y', 'S', 'P') 
  and car_model_id in (
    select 
      car_model_id 
    from 
      lca_car_model 
    where 
      car_model_type = 'I' 
      and car_model_definition_type = 'F'
  );

insert into lca_car_model_attribute(
  	car_model_attribute_id,
	car_model_id, 
	attribute_type,
	included,
	value
) 
select 
  nextval('s_lca_car_model_attribute'), 
  cm.car_model_id, 
  'Y', 
  true, 
  fc.version_code 
from 
  lca_car_model cm 
  join esy_fpc_vehicle fc on cm.full_car_model_version_code = fc.bmvss_code 
  and cm.market_mandant_id = fc.market_mandant_id 
where 
  cm.car_model_type = 'I' 
  and cm.full_car_model_version_code is not null 
  and cm.car_model_definition_type = 'F';

update 
  lca_calculated_car_model_attribute_conditions 
set 
  is_logistic_car_model_version_condition_included = subquery.version_code_exist, 
  logistic_car_model_version_condition = subquery.logicla_version_code 
from 
  (
    select 
      true as version_code_exist, 
      fc.version_code as logicla_version_code, 
      cm.car_model_id as car_model_id_2 
    from 
      lca_car_model cm 
      join esy_fpc_vehicle fc on cm.full_car_model_version_code = fc.bmvss_code 
      and cm.market_mandant_id = fc.market_mandant_id
  ) as subquery 
where 
  car_model_id in (
    select 
      car_model_id 
    from 
      lca_car_model 
    where 
      car_model_type = 'I' 
      and car_model_definition_type = 'F'
  ) 
  and car_model_id = subquery.car_model_id_2;

update 
  lca_calculated_car_model_attribute_conditions 
set 
  is_commercial_car_model_version_condition_included = false, 
  commercial_car_model_version_condition = null  
where 
  car_model_id in (
    select 
      car_model_id 
    from 
      lca_car_model 
    where 
      car_model_type = 'I' 
      and car_model_definition_type = 'F'
  );

update lca_car_model set is_car_model_version_data_generated=false,is_car_model_option_data_generated=false where car_model_type='I' and car_model_definition_type='F';

commit;