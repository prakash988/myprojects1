/*
Created: 26.8.2013
Modified: 28.8.2013
Model: PSA Fleet Sales (1.0.1.2)
Database: MS SQL Server 2008
*/

/* dsy_dealer_person */

ALTER TABLE dsy_dealer_person ADD user_id Int NULL;
go
ALTER TABLE dsy_dealer_person DROP COLUMN salutation;
go
ALTER TABLE dsy_dealer_person ADD salutation_id Int NULL;
go
ALTER TABLE dsy_dealer_person DROP COLUMN valid_since;
go
ALTER TABLE dsy_dealer_person DROP COLUMN valid_until;
go
ALTER TABLE dsy_dealer_person DROP COLUMN birthday;
go
ALTER TABLE dsy_dealer_person ADD mobile Varchar(20) NULL;
go
ALTER TABLE dsy_dealer_person ADD active Bit NOT NULL;
go

CREATE INDEX idx_dsy_dealer_person_2 ON dsy_dealer_person (user_id)
go
CREATE INDEX idx_dsy_dealer_person_3 ON dsy_dealer_person (salutation_id)
go


/* lsy_sales_area */

ALTER TABLE lsy_sales_area ADD mandant_id Int NOT NULL;
go

CREATE INDEX idx_lsy_sales_area_1 ON lsy_sales_area (mandant_id)
go


/* dsy_dealer */

ALTER TABLE dsy_dealer ADD mobile Varchar(20) NULL;
go
ALTER TABLE dsy_dealer ADD www Varchar(200) NULL;
go
ALTER TABLE dsy_dealer ADD dealer_status_id Int NOT NULL;
go


CREATE INDEX idx_dsy_dealer_3 ON dsy_dealer (dealer_status_id)
go


/* lsy_dealer_status */


CREATE TABLE lsy_dealer_status
(
 dealer_status_id Int NOT NULL,
 status_code Varchar(30) NOT NULL,
 status_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_dealer_status ADD CONSTRAINT pk_lsy_dealer_status PRIMARY KEY (dealer_status_id)
go

ALTER TABLE lsy_dealer_status ADD CONSTRAINT ak_lsy_dealer_status_1 UNIQUE (status_code)
go


/* lsy_salutation */


CREATE TABLE lsy_salutation
(
 salutation_id Int NOT NULL,
 salutation_code Varchar(30) NOT NULL,
 salutation_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_salutation ADD CONSTRAINT pk_lsy_salutation PRIMARY KEY (salutation_id)
go

ALTER TABLE lsy_salutation ADD CONSTRAINT ak_lsy_salutation_1 UNIQUE (salutation_code)
go



CREATE FUNCTION resolveDealerActivity (@aDealerStatusCode VarChar(30))
RETURNS Bit
BEGIN
  DECLARE @result Bit;

  if (@aDealerStatusCode = '1')
    SET @result = 1;	
  else   
    SET @result = 0;    
  return @result; 
END
go


CREATE VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.sales_contract as sales_contract,
  d.service_contract as service_contract,
  sa.sales_area_name as sales_area_name
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)
     join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id) 
 

go

CREATE VIEW v_dealer_person_for_grid
 AS
  select
  dp.dealer_person_id as dealer_person_id,
  dp.dealer_id as dealer_id,
  s.salutation_name as salutation,
  dp.first_name as first_name,
  dp.last_name as last_name,
  dp.email as email,
  dp.phone as phone,
  dp.mobile as mobile,
  dp.active as active
   
from dsy_dealer_person dp
     left outer join lsy_salutation s on (s.salutation_id = dp.salutation_id)
go




ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_3 FOREIGN KEY (dealer_status_id) REFERENCES lsy_dealer_status (dealer_status_id)
go
ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id)
go
ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_3 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id)
go