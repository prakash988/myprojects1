/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/



CREATE TABLE dsy_system_contact_person
(
 system_contact_person_id Int NOT NULL,
 mandant_id Int NOT NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 job_name Nvarchar(100) NULL,
 phone Varchar(20) NULL,
 fax Varchar(20) NULL,
 email Varchar(100) NULL,
 photo_id Int NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dsy_system_contact_person_1 ON dsy_system_contact_person (mandant_id)
go

CREATE INDEX idx_dsy_system_contact_person_2 ON dsy_system_contact_person (photo_id)
go

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT pk_dsy_system_contact_person PRIMARY KEY (system_contact_person_id)
go

CREATE TRIGGER tiu_dsy_system_contact_person
  ON dsy_system_contact_person
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_system_contact_person SET change_date = CURRENT_TIMESTAMP FROM dsy_system_contact_person as entity     INNER JOIN inserted as i ON entity.system_contact_person_id = i.system_contact_person_id END
go

CREATE VIEW v_contract_employee_certificate_for_grid
 AS
  select
  cec.contract_employee_certificate_id as contract_employee_certificate_id,
  cec.contract_id as contract_id,
  co.customer_id as customer_id,
  cec.certificate_number as certificate_number,
  cec.valid_until as valid_until,
  dbo.resolveDisplayName(cec.first_name, cec.last_name) as employee_name,
  dbo.resolveDisplayName(gu.first_name, gu.last_name) as generated_by_user_name,
  cec.generated_at as generated_at,
  cec.is_used as is_used
  
from dcu_contract_employee_certificate cec
     join dcu_contract co on (co.contract_id = cec.contract_id)
     join dsy_user gu on (gu.user_id = cec.generated_by)
go

CREATE VIEW v_customer_user_for_grid
 AS
  select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,
  d.mandant_id as mandant_id,
  s.salutation_name as salutation,
  u.first_name as first_name,
  u.last_name as last_name,
  cu.job_name as job_name,
  cu.street as street,
  cu.street_number as street_number,
  cu.city as city,
  cu.zip as zip,
  cu.business_phone as business_phone,
  cu.fax as fax,
  u.email as email,
  ur.user_role_code as user_role_code,
  dbo.resolveDisplayName(cuu.first_name, cuu.last_name) as created_by_user_name,
  cu.create_date as created_at,
  case when u.active = 1 and cu.first_login_date is not null then 1 else 0 end as active
  
from dcu_customer_user cu
     join dsy_user u on (u.user_id = cu.user_id)
     join dcu_customer c on (c.customer_id = cu.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lsy_salutation s on (s.salutation_id = cu.salutation_id)
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_id
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) ur on (ur.user_id = u.user_id and ur.mandant_id = d.mandant_id)
     left outer join dsy_user cuu on (cuu.user_id = cu.create_user_id)

go

ALTER TABLE dsy_system_contact_person ADD CONSTRAINT rel_dsy_system_contact_person_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dsy_system_contact_person ADD CONSTRAINT rel_dsy_system_contact_person_2 FOREIGN KEY (photo_id) REFERENCES dre_document (document_id)
go

