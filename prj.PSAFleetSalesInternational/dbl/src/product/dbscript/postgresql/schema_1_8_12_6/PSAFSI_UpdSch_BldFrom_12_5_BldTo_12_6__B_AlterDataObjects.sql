/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_dealer_mandant_group DROP CONSTRAINT rel_dsy_dealer_mandant_group_3;
ALTER TABLE dsy_dealer_mandant_group DROP CONSTRAINT rel_dsy_dealer_mandant_group_2;
ALTER TABLE dsy_dealer_mandant_group DROP CONSTRAINT rel_dsy_dealer_mandant_group_1;

DROP TRIGGER tu_dsy_dealer_mandant_group ON dsy_dealer_mandant_group;
DROP TRIGGER ti_dsy_dealer_mandant_group ON dsy_dealer_mandant_group;

DROP INDEX uidx_dsy_dealer_mandant_group_3;
DROP INDEX uidx_dsy_dealer_mandant_group_2;
DROP INDEX uidx_dsy_dealer_mandant_group_1;

ALTER TABLE dsy_dealer_mandant_group DROP CONSTRAINT pk_dsy_dealer_mandant_group;

DROP TABLE dsy_dealer_mandant_group;

DROP SEQUENCE s_dsy_dealer_mandant_group;


ALTER TABLE dsy_dealer ADD used_business_type Character(1)
        CONSTRAINT dealer_business_type_check CHECK (used_business_type in ('N', 'C'));

begin transaction;

update dsy_dealer
set used_business_type = case when mod(market_mandant_id, 100) = 13 then 'C' else 'N' end
where active;

commit;


ALTER TABLE dsy_dealer ADD CONSTRAINT check_dsy_dealer_1 CHECK (active = false or used_business_type is not null);


ALTER TABLE lsy_sales_area ADD business_type Character(1)
        CONSTRAINT dealer_business_type_check CHECK (business_type in ('N', 'C'));

begin transaction;

update lsy_sales_area
set business_type = case when mod(market_mandant_id, 100) = 13 then 'C' else 'N' end
where sales_area_type = 'D';

commit;

ALTER TABLE lsy_sales_area DROP CONSTRAINT check_lsy_sales_area_1;
ALTER TABLE lsy_sales_area ADD CONSTRAINT check_lsy_sales_area_1 CHECK ((sales_area_type = 'D' and region_id is not null and business_type is not null and responsible_user_id is null) or
(sales_area_type in ('Z', 'F') and region_id is null and business_type is null));


DROP VIEW v_sales_area_for_grid;

CREATE VIEW v_sales_area_for_grid
 AS
select 
  sa.sales_area_id as sales_area_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  sa.sales_area_code as sales_area_code,
  sa.sales_area_name as sales_area_name, 
  sa.sales_area_type as sales_area_type,   
  sa.business_type as business_type,
  r.region_code as region_code,
  r.region_name as region_name, 
  u.user_id as responsible_user_id,
  resolveDisplayName(u.first_name, u.last_name) as responsible_user_name,
  sa.valid_until as valid_until,
  (select sa2.sales_area_name 
   from lsy_sales_area_relation sar 
        join lsy_sales_area sa2 on (sa2.sales_area_id = sar.master_sales_area_id)
   where sar.master_sales_area_type = 'Z' and sar.slave_sales_area_id = sa.sales_area_id) as zone_manager_sales_area_name,
  (select sa2.sales_area_name 
   from lsy_sales_area_relation sar 
        join lsy_sales_area sa2 on (sa2.sales_area_id = sar.master_sales_area_id)
   where sar.master_sales_area_type = 'F' and sar.slave_sales_area_id = sa.sales_area_id) as f2m_sales_area_name,
  (select string_agg(sa2.sales_area_name, ', ' order by sa2.sales_area_name) 
   from lsy_sales_area_relation sar 
        left outer join lsy_sales_area sa2 on (sa2.sales_area_id = sar.slave_sales_area_id)
   where sar.master_sales_area_id = sa.sales_area_id) as dealer_sales_area_names
    
from lsy_sales_area sa
     join lsy_market_mandant mm on (mm.market_mandant_id = sa.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_region r on (r.region_id = sa.region_id)
     left outer join dsy_user u on (u.user_id = sa.responsible_user_id)      
;


