/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_for_grid;

ALTER TABLE lca_vehicle_segment DROP CONSTRAINT rel_lca_vehicle_segment_1;
ALTER TABLE dcu_customer_vehicle_segment DROP CONSTRAINT rel_dcu_customer_vehicle_segment_2;
ALTER TABLE dcu_customer_vehicle_segment DROP CONSTRAINT rel_dcu_customer_vehicle_segment_1;

DROP TRIGGER tu_dcu_customer_vehicle_segment ON dcu_customer_vehicle_segment;
DROP TRIGGER ti_dcu_customer_vehicle_segment ON dcu_customer_vehicle_segment;

DROP INDEX idx_dcu_customer_vehicle_segment_2;
DROP INDEX idx_dcu_customer_vehicle_segment_1;

ALTER TABLE dcu_customer_vehicle_segment DROP CONSTRAINT ak_dcu_customer_vehicle_segment_1;
ALTER TABLE dcu_customer_vehicle_segment DROP CONSTRAINT pk_dcu_customer_vehicle_segment;

DROP TABLE dcu_customer_vehicle_segment;

DROP TRIGGER tu_lca_vehicle_segment ON lca_vehicle_segment;
DROP TRIGGER ti_lca_vehicle_segment ON lca_vehicle_segment;

DROP INDEX idx_lca_vehicle_segment_1;
ALTER TABLE lca_vehicle_segment DROP CONSTRAINT ak_lca_vehicle_segment_2;
ALTER TABLE lca_vehicle_segment DROP CONSTRAINT ak_lca_vehicle_segment_1;
ALTER TABLE lca_vehicle_segment DROP CONSTRAINT pk_lca_vehicle_segment;

DROP TABLE lca_vehicle_segment;

DROP SEQUENCE s_dcu_customer_vehicle_segment;
DROP SEQUENCE s_lca_vehicle_segment;


ALTER TABLE ONLY dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and approved_discount is null) or
(state = 'N' and car_model_id is not null and valid_since is null and valid_until is null and transform_type is null and approved_discount is null) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null))
;

CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_names,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,  
  coalesce(
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total =true),
	  (select sum(ccp.car_count)
      from dcu_customer_car_pool ccp
	       join lca_car_segment cs on (cs.car_segment_id = ccp.car_segment_id)
      where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id and ccp.is_total = true and cs.is_estimated_total = false)
   ) as car_count
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', current_date)) 
;

