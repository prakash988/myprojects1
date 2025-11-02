/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_sales_area_for_grid;

ALTER TABLE lsy_sales_area ADD is_default Boolean;

begin transaction;

update lsy_sales_area
set is_default = false;

commit;

ALTER TABLE lsy_sales_area ALTER COLUMN is_default SET NOT NULL;


CREATE VIEW v_sales_area_for_grid AS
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
    sa.is_default as is_default,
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


