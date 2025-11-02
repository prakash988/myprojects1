/*
  Inserts external car brands for France (SIRWEB)

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into eca_external_car_brand (external_car_brand_id, external_system_id, car_brand_id, market_id, external_data_ident)
select
  nextval('s_eca_external_car_brand') as external_car_brand_id,
  20 as external_system_id,
  x.car_brand_id,
  6 as market_id,
  x.external_data_ident
from (
select
  cb.car_brand_id,
  case 
    when upper(cb.car_brand_name) = 'PEUGEOT' then 'PEUGEOT'
    when upper(cb.car_brand_name) = 'CITROEN' then 'CITROEN'
    when upper(cb.car_brand_name) = 'DS' then 'DS'
    when upper(cb.car_brand_name) = 'OPEL' then 'OPEL'
    when upper(cb.car_brand_name) = 'VAUXHALL' then 'VAUXHALL'
    when upper(cb.car_brand_name) = 'FIAT' then 'FIAT'
    when upper(cb.car_brand_name) = 'ALFA ROMEO' then 'ALFA ROMEO'
    when upper(cb.car_brand_name) = 'LANCIA' then 'LANCIA'
    when upper(cb.car_brand_name) = 'JEEP' then 'JEEP'
    when upper(cb.car_brand_name) = 'ABARTH' then 'ABARTH'
    when upper(cb.car_brand_name) = 'TOYOTA' then 'TOYOTA'
    when upper(cb.car_brand_name) = 'VW' then 'VOLKSWAGEN'
    when upper(cb.car_brand_name) = 'FORD' then 'FORD'
	else null
  end as external_data_ident
from lca_car_brand cb
) x	
where x.external_data_ident is not null and not exists (select 1 from eca_external_car_brand ecb where ecb.car_brand_id = x.car_brand_id and ecb.market_id = 6);

commit;