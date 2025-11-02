/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD rrdi_number Varchar(10) NULL
go

ALTER TABLE dsy_dealer ADD sales_contract Bit NULL
go

ALTER TABLE dsy_dealer ADD service_contract Bit NULL
go

ALTER TABLE dsy_dealer ADD spare_parts_sales_contract Bit NULL
go

begin transaction
go

update dsy_dealer
set rrdi_number = dealer_number, sales_contract = 1, service_contract = 0, spare_parts_sales_contract = 0
go

commit
go

ALTER TABLE dsy_dealer ALTER COLUMN rrdi_number Varchar(10) NOT NULL
go

ALTER TABLE dsy_dealer ALTER COLUMN sales_contract Bit NOT NULL
go

ALTER TABLE dsy_dealer ALTER COLUMN service_contract Bit NOT NULL
go

ALTER TABLE dsy_dealer ALTER COLUMN spare_parts_sales_contract Bit NOT NULL
go

ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_2 UNIQUE (rrdi_number,mandant_id)
go




ALTER TABLE dco_contact_participant ADD contact_person_id Int NULL
go

ALTER TABLE dco_contact_participant DROP CONSTRAINT check_dco_contact_participant_1
go

ALTER TABLE dco_contact_participant ADD CONSTRAINT check_dco_contact_participant_1 CHECK (((dealer_person_id is null) and (customer_person_id is not null) and (contact_person_id is null)) or
((dealer_person_id is not null) and (customer_person_id is null) and (contact_person_id is null)) or
((dealer_person_id is null) and (customer_person_id is null) and (contact_person_id is not null))
)
go

CREATE INDEX idx_dco_contact_participant_4 ON dco_contact_participant (contact_person_id)
go




ALTER TABLE dco_contact_protocol ADD decision Nvarchar(500) NULL
go

ALTER TABLE dco_contact_protocol ADD responsibility Nvarchar(500) NULL
go

ALTER TABLE dco_contact_protocol ALTER COLUMN deadline Nvarchar(500) NULL
go


begin transaction
go

update dcu_customer
set customer_care_type = 'D'
where customer_classification_id is null
go

commit
go

ALTER TABLE dcu_customer ADD CONSTRAINT check_dcu_customer_1 CHECK ((customer_care_type = 'K' and customer_classification_id is not null) or
(customer_care_type <> 'K' and customer_classification_id is null))
go



CREATE TABLE dco_contact_person
(
 contact_person_id Int NOT NULL,
 salutation_id Int NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 phone Varchar(20) NULL,
 email Varchar(100) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dco_contact_person_1 ON dco_contact_person (salutation_id)
go

ALTER TABLE dco_contact_person ADD CONSTRAINT pk_dco_contact_person PRIMARY KEY (contact_person_id)
go


ALTER FUNCTION resolveContactParticipants (@aContactId bigint)
RETURNS NVarChar(max)
BEGIN
  DECLARE @contactParticipants NVarChar(max);     
  DECLARE @participantName NVarChar(100);     
  
  DECLARE participantsCursor CURSOR FOR 
    select 
      case 
        when dp.dealer_person_id is not null then dbo.resolveDisplayName(dp.first_name, dp.last_name)
        when cp.customer_person_id is not null then dbo.resolveDisplayName(cp.first_name, cp.last_name)
        when ctp.contact_person_id is not null then dbo.resolveDisplayName(ctp.first_name, ctp.last_name)
        else null
      end as participant_name  
    from dco_contact_participant cop
         left outer join dsy_dealer_person dp on (dp.dealer_person_id = cop.dealer_person_id)
         left outer join dcu_customer_person cp on (cp.customer_person_id = cop.customer_person_id)
         left outer join dco_contact_person ctp on (ctp.contact_person_id = cop.contact_person_id)
    where cop.contact_id = @aContactId;
         
  
  SET @contactParticipants = ''

  OPEN participantsCursor;
  FETCH NEXT FROM participantsCursor INTO @participantName;

  WHILE @@FETCH_STATUS = 0
  BEGIN
    if (@contactParticipants <> '') begin
      SET @contactParticipants = @contactParticipants + ', ';
    end
    SET @contactParticipants = @contactParticipants + @participantName; 

    FETCH NEXT FROM participantsCursor INTO @participantName;
  END

  CLOSE participantsCursor;
  DEALLOCATE participantsCursor; 

  return @contactParticipants;
END
go




ALTER TABLE dco_contact_person ADD CONSTRAINT rel_dco_contact_person_1 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id)
go
ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_4 FOREIGN KEY (contact_person_id) REFERENCES dco_contact_person (contact_person_id)
go
