/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer ADD is_new_customer Bit;

begin transaction
go

update dcu_customer
set is_new_customer = 0;

commit
go

ALTER TABLE dcu_customer ALTER COLUMN is_new_customer Bit NOT NULL;



CREATE TABLE dcu_customer_sales_target
(
 customer_sales_target_id Int NOT NULL,
 customer_id Int NOT NULL,
 year Int NOT NULL
        CONSTRAINT year_check_2 CHECK ((year >= 1900) and (year <= 2100) ),
 month Int NOT NULL
        CONSTRAINT month_check_2 CHECK ((month >= 1 and month <= 12)),
 sales_target Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_sales_target_1 ON dcu_customer_sales_target (customer_id)
go

ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT pk_dcu_customer_sales_target PRIMARY KEY (customer_sales_target_id)
go

ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT ak_dcu_customer_sales_target_1 UNIQUE (customer_id,year,month)
go

CREATE TRIGGER tiu_dcu_customer_sales_target
  ON dcu_customer_sales_target
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_sales_target SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_sales_target as entity     INNER JOIN inserted as i ON entity.customer_sales_target_id = i.customer_sales_target_id END
go

CREATE VIEW v_customer_performance_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  case when d.is_mandant_dealer = 1 then 0 else 1 end as is_local_dealer,
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name,
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until,
  0 as current_quarter_sales_target,
  0 as current_quarter_first_registration_date_based_applications,
  0 as current_quarter_sales_contract_date_based_applications,
  0.00 as current_quarter_first_registration_date_based_percentage,
  0.00 as current_quarter_sales_contract_date_based_percentage,
  0 as current_year_sales_target,
  0 as current_year_first_registration_date_based_applications,
  0 as current_year_sales_contract_date_based_applications,
  0.00 as current_year_first_registration_date_based_percentage,
  0.00 as current_year_sales_contract_date_based_percentage
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
go



ALTER TABLE dcu_customer_sales_target ADD CONSTRAINT rel_dcu_customer_sales_target_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
