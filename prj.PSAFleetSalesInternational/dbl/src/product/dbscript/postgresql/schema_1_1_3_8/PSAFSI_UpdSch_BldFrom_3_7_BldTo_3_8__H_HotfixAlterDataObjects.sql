/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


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
  usa.user_id as responsible_user_id,
  resolveDisplayName(u.first_name, u.last_name) as responsible_user_name
    
from lsy_sales_area sa
     join lsy_market_mandant mm on (mm.market_mandant_id = sa.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id)
     left outer join dsy_user u on (u.user_id = usa.user_id)
;
