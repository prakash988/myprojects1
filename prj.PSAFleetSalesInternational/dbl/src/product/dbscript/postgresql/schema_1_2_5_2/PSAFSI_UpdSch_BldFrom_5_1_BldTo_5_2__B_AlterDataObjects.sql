/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE esy_arcad_zone DROP CONSTRAINT ak_esy_arcad_zone_1
;

ALTER TABLE esy_arcad_actor_zone DROP CONSTRAINT ak_esy_arcad_actor_zone
;

CREATE UNIQUE INDEX uidx_esy_arcad_actor_zone_1 ON esy_arcad_actor_zone (market_mandant_id,rrdi_number,nature_code,zone_code,region_code,created_at)
;
CREATE UNIQUE INDEX uidx_esy_arcad_zone_1 ON esy_arcad_zone (market_mandant_id,zone_code,region_code,business_type,created_at)
;


begin transaction;

update lsy_sales_area sa
set sales_area_code = sa.sales_area_code || '-' || (case when r.is_default = true then '' else r.region_code end)
from lsy_region r  
where (r.region_id = sa.region_id) and (sa.sales_area_type = 'D');


commit;