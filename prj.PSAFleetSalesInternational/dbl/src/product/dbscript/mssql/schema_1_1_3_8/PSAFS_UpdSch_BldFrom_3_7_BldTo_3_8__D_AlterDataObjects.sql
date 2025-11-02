/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD preferred_kam_sales_area_id Int NULL
go

CREATE INDEX idx_dsy_dealer_8 ON dsy_dealer (preferred_kam_sales_area_id)
go


ALTER VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,      
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name, 
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)  
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(d.preferred_kam_sales_area_id, d.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
     
go


ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_8 FOREIGN KEY (preferred_kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go

