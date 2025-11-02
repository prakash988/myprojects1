/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD webdac_oic Character varying(30);


ALTER TABLE esy_arcad_webdac_reference ADD oic Character varying(30);

begin transaction;

update esy_arcad_webdac_reference
set oic = 'xxx';

commit;

ALTER TABLE esy_arcad_webdac_reference ALTER COLUMN oic SET NOT NULL;



DROP VIEW v_dealer_for_grid
;
CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_number as dealer_number,   
  d.webdac_number as webdac_number,   
  d.webdac_oic as webdac_oic, 
  d.dealer_name as dealer_name,
  d.active as active,
  d.city as city,
  d.zip as zip,      
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))   
     left outer join lsy_sales_area_relation sar on (sar.slave_sales_area_id = sa.sales_area_id and sar.master_sales_area_type = 'Z')
     left outer join lsy_sales_area msa on (msa.sales_area_id = sar.master_sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = msa.responsible_user_id)   

;


