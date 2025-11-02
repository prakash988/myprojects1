/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_person ADD active Bit NULL
go

begin transaction
go

update dcu_customer_person
set active = 1
go

commit
go

ALTER TABLE dcu_customer_person ALTER COLUMN active Bit NOT NULL
go



ALTER TABLE dcu_customer ADD customer_classification_id Int NULL
go

CREATE INDEX idx_lcu_customer_6 ON dcu_customer (customer_classification_id)
go



ALTER TABLE dco_contact DROP
  COLUMN is_unreachable
go





CREATE TABLE dcu_customer_mandant_group
(
 customer_mandant_group_id Int NOT NULL,
 peugeot_customer_id Int NOT NULL,
 citroen_customer_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE UNIQUE INDEX uidx_dcu_customer_mandant_group_1 ON dcu_customer_mandant_group (peugeot_customer_id)
go

CREATE UNIQUE INDEX uidx_dcu_customer_mandant_group_2 ON dcu_customer_mandant_group (citroen_customer_id)
go

ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT pk_dcu_customer_mandant_group PRIMARY KEY (customer_mandant_group_id)
go



CREATE TABLE lcu_customer_classification
(
 customer_classification_id Int NOT NULL,
 mandant_id Int NOT NULL,
 customer_classification_code Varchar(30) NOT NULL,
 customer_classification_name Nvarchar(50) NOT NULL,
 customer_care_type Char(1) NOT NULL
        CONSTRAINT customer_classification_customer_care_type_check CHECK (customer_care_type in ('D', 'K')),
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_classification_1 ON lcu_customer_classification (mandant_id)
go

ALTER TABLE lcu_customer_classification ADD CONSTRAINT pk_lcu_customer_classification PRIMARY KEY (customer_classification_id)
go

ALTER TABLE lcu_customer_classification ADD CONSTRAINT ak_lcu_customer_classification_1 UNIQUE (mandant_id,customer_classification_code)
go



CREATE TABLE dco_contact_mandant_group
(
 contact_mandant_group_id Int NOT NULL,
 peugeot_contact_id Int NOT NULL,
 citroen_contact_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE UNIQUE INDEX uidx_dco_contact_mandant_group_1 ON dco_contact_mandant_group (peugeot_contact_id)
go

CREATE UNIQUE INDEX uidx_dco_contact_mandant_group_2 ON dco_contact_mandant_group (citroen_contact_id)
go

ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT pk_dco_contact_mandant_group PRIMARY KEY (contact_mandant_group_id)
go


ALTER VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDisplayName(dp.first_name, dp.last_name) as responsible_dealer_person_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  null as contract_type,
  CONVERT(Datetime2, null, 20) as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = sa.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)

go




ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_1 FOREIGN KEY (peugeot_customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_mandant_group ADD CONSTRAINT rel_dcu_customer_mandant_group_2 FOREIGN KEY (citroen_customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE lcu_customer_classification ADD CONSTRAINT rel_lcu_customer_classification_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_lcu_customer_6 FOREIGN KEY (customer_classification_id) REFERENCES lcu_customer_classification (customer_classification_id)
go
ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_1 FOREIGN KEY (peugeot_contact_id) REFERENCES dco_contact (contact_id)
go
ALTER TABLE dco_contact_mandant_group ADD CONSTRAINT rel_dco_contact_mandant_group_2 FOREIGN KEY (citroen_contact_id) REFERENCES dco_contact (contact_id)
go