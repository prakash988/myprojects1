/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD is_scoring_tool_supported Boolean;

begin transaction;

update dsy_dealer
set is_scoring_tool_supported = false;

commit;

ALTER TABLE dsy_dealer ALTER COLUMN is_scoring_tool_supported SET NOT NULL;


ALTER TABLE dsy_system_configuration ADD is_scoring_tool_supported Boolean;
ALTER TABLE dsy_system_configuration ADD is_scoring_tool_supported_for_all_dealers Boolean;
ALTER TABLE dsy_system_configuration ADD max_automatic_solicitation_car_pool_difference_threshold Integer;
ALTER TABLE dsy_system_configuration ADD max_automatic_solicitation_car_pool_car_count_ratio_threshold Numeric(4,2);

begin transaction;

update dsy_system_configuration
set is_scoring_tool_supported = false, is_scoring_tool_supported_for_all_dealers = false;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_scoring_tool_supported SET NOT NULL;
ALTER TABLE dsy_system_configuration ALTER COLUMN is_scoring_tool_supported_for_all_dealers SET NOT NULL;

ALTER TABLE dsy_system_configuration ADD CONSTRAINT check_dsy_system_configuration_2 CHECK ((is_scoring_tool_supported = true and max_automatic_solicitation_car_pool_difference_threshold is not null and max_automatic_solicitation_car_pool_car_count_ratio_threshold is not null) or
(is_scoring_tool_supported = false and is_scoring_tool_supported_for_all_dealers = false));


ALTER TABLE dpr_protocol_solicitation ADD protocol_solicitation_type Character(1) 
        CONSTRAINT protocol_solicitation_type_check CHECK (protocol_solicitation_type in ('P', 'S'));
ALTER TABLE dpr_protocol_solicitation ADD scoring_group_id Integer;

begin transaction;

update dpr_protocol_solicitation
set protocol_solicitation_type = 'P';

commit;

CREATE INDEX idx_dpr_protocol_solicitation_6 ON dpr_protocol_solicitation (scoring_group_id);

ALTER TABLE dpr_protocol_solicitation ALTER COLUMN protocol_solicitation_type SET NOT NULL;



ALTER TABLE dpr_protocol_solicitation_car_pool ADD car_pool_type Character(1) 
        CONSTRAINT protocol_solicitation_car_pool_type_check CHECK (car_pool_type in ('D', 'S', 'E'));
		
begin transaction;

update dpr_protocol_solicitation_car_pool
set car_pool_type = 'D';

commit;
		
ALTER TABLE dpr_protocol_solicitation_car_pool ALTER COLUMN car_pool_type SET NOT NULL;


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
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name,
  (sc.is_scoring_tool_supported and (sc.is_scoring_tool_supported_for_all_dealers or d.is_scoring_tool_supported)) as is_scoring_tool_supported
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)    
     join dsy_system_configuration sc on (sc.market_mandant_id = d.market_mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))   
     left outer join lsy_sales_area_relation sar on (sar.slave_sales_area_id = sa.sales_area_id and sar.master_sales_area_type = 'Z')
     left outer join lsy_sales_area msa on (msa.sales_area_id = sar.master_sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = msa.responsible_user_id)   

;

ALTER TABLE dpr_protocol_solicitation ADD CONSTRAINT rel_dpr_protocol_solicitation_6 FOREIGN KEY (scoring_group_id) REFERENCES dpr_scoring_group (scoring_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
