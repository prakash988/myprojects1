/*
Created: 26.08.2013
Modified: 15.01.2019
Model: HD Sales Management (1.0.1.0)
Database: MS SQL Server 2008
*/


-- Create tables section -------------------------------------------------

-- Table dsy_user

CREATE TABLE dsy_user
(
 user_id Int NOT NULL,
 login_name Nvarchar(50) NOT NULL,
 password Nvarchar(50) NOT NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 visible Bit NOT NULL,
 dealer_id Int NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_user

CREATE INDEX idx_dsy_user_1 ON dsy_user (dealer_id)
go

-- Add keys for table dsy_user

ALTER TABLE dsy_user ADD CONSTRAINT pk_dsy_user PRIMARY KEY (user_id)
go

ALTER TABLE dsy_user ADD CONSTRAINT ak_dsy_user_1 UNIQUE (login_name)
go

-- Create triggers for table dsy_user

CREATE TRIGGER tiu_dsy_user
  ON dsy_user
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user SET change_date = CURRENT_TIMESTAMP FROM dsy_user as entity     INNER JOIN inserted as i ON entity.user_id = i.user_id END
go

-- Table lsy_user_role_def

CREATE TABLE lsy_user_role_def
(
 user_role_def_id Int NOT NULL,
 user_role_code Varchar(30) NOT NULL,
 user_role_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table lsy_user_role_def

ALTER TABLE lsy_user_role_def ADD CONSTRAINT pk_lsy_user_role_def PRIMARY KEY (user_role_def_id)
go

ALTER TABLE lsy_user_role_def ADD CONSTRAINT ak_lsy_user_role_def_1 UNIQUE (user_role_code)
go

-- Create triggers for table lsy_user_role_def

CREATE TRIGGER tiu_lsy_user_role_def
  ON lsy_user_role_def
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_user_role_def SET change_date = CURRENT_TIMESTAMP FROM lsy_user_role_def as entity     INNER JOIN inserted as i ON entity.user_role_def_id = i.user_role_def_id END
go

-- Table dsy_user_role

CREATE TABLE dsy_user_role
(
 user_role_id Int NOT NULL,
 user_id Int NOT NULL,
 user_role_def_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_user_role

CREATE INDEX idx_dsy_user_role_1 ON dsy_user_role (user_id)
go

CREATE INDEX idx_dsy_user_role_2 ON dsy_user_role (user_role_def_id)
go

-- Add keys for table dsy_user_role

ALTER TABLE dsy_user_role ADD CONSTRAINT pk_dsy_user_role PRIMARY KEY (user_role_id)
go

ALTER TABLE dsy_user_role ADD CONSTRAINT ak_dsy_user_role_1 UNIQUE (user_id,user_role_def_id)
go

-- Create triggers for table dsy_user_role

CREATE TRIGGER tiu_dsy_user_role
  ON dsy_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_role SET change_date = CURRENT_TIMESTAMP FROM dsy_user_role as entity     INNER JOIN inserted as i ON entity.user_role_id = i.user_role_id END
go

-- Table dsy_dealer

CREATE TABLE dsy_dealer
(
 dealer_id Int NOT NULL,
 dealer_number Varchar(10) NOT NULL,
 dealer_name Nvarchar(100) NULL,
 street Nvarchar(50) NULL,
 street_number Varchar(20) NULL,
 city Nvarchar(50) NULL,
 zip Varchar(10) NULL,
 phone Varchar(20) NULL,
 fax Varchar(20) NULL,
 mobile Varchar(20) NULL,
 email Varchar(100) NULL,
 www Varchar(200) NULL,
 district_id Int NULL,
 main_dealer_id Int NULL,
 active Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_dealer

CREATE INDEX idx_dsy_dealer_1 ON dsy_dealer (district_id)
go

CREATE INDEX idx_dsy_dealer_2 ON dsy_dealer (main_dealer_id)
go

-- Add keys for table dsy_dealer

ALTER TABLE dsy_dealer ADD CONSTRAINT pk_dsy_dealer PRIMARY KEY (dealer_id)
go

ALTER TABLE dsy_dealer ADD CONSTRAINT ak_dsy_dealer_1 UNIQUE (dealer_number)
go

-- Create triggers for table dsy_dealer

CREATE TRIGGER tiu_dsy_dealer
  ON dsy_dealer
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_dealer SET change_date = CURRENT_TIMESTAMP FROM dsy_dealer as entity     INNER JOIN inserted as i ON entity.dealer_id = i.dealer_id END
go

-- Table lsy_district

CREATE TABLE lsy_district
(
 district_id Int NOT NULL,
 region_id Int NOT NULL,
 district_code Varchar(30) NOT NULL,
 district_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table lsy_district

CREATE INDEX idx_lsy_district_1 ON lsy_district (region_id)
go

-- Add keys for table lsy_district

ALTER TABLE lsy_district ADD CONSTRAINT pk_lsy_district PRIMARY KEY (district_id)
go

ALTER TABLE lsy_district ADD CONSTRAINT ak_lsy_district_1 UNIQUE (district_code)
go

-- Create triggers for table lsy_district

CREATE TRIGGER tiu_lsy_district
  ON lsy_district
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_district SET change_date = CURRENT_TIMESTAMP FROM lsy_district as entity     INNER JOIN inserted as i ON entity.district_id = i.district_id END
go

-- Table dsy_user_district

CREATE TABLE dsy_user_district
(
 user_district_id Int NOT NULL,
 user_id Int NOT NULL,
 district_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_user_district

CREATE INDEX idx_dsy_user_district_1 ON dsy_user_district (user_id)
go

CREATE INDEX idx_dsy_user_district_2 ON dsy_user_district (district_id)
go

-- Add keys for table dsy_user_district

ALTER TABLE dsy_user_district ADD CONSTRAINT pk_dsy_user_district PRIMARY KEY (user_district_id)
go

ALTER TABLE dsy_user_district ADD CONSTRAINT ak_dsy_user_district_1 UNIQUE (user_id,district_id)
go

-- Create triggers for table dsy_user_district

CREATE TRIGGER tiu_dsy_user_district
  ON dsy_user_district
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_district SET change_date = CURRENT_TIMESTAMP FROM dsy_user_district as entity     INNER JOIN inserted as i ON entity.user_district_id = i.user_district_id END
go

-- Table dre_resource_data

CREATE TABLE dre_resource_data
(
 resource_data_id Int NOT NULL,
 bin_resource_data Varbinary(max) NULL,
 text_resource_data Nvarchar(max) NULL,
 resource_data_format_type Char(1) NOT NULL
        CONSTRAINT resource_data_format_type_check CHECK (resource_data_format_type in ('B', 'Z')),
 data_size Int NOT NULL,
 stored_data_size Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table dre_resource_data

ALTER TABLE dre_resource_data ADD CONSTRAINT pk_dre_resource_data PRIMARY KEY (resource_data_id)
go

-- Create triggers for table dre_resource_data

CREATE TRIGGER tiu_dre_resource_data
  ON dre_resource_data
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dre_resource_data SET change_date = CURRENT_TIMESTAMP FROM dre_resource_data as entity     INNER JOIN inserted as i ON entity.resource_data_id = i.resource_data_id END
go

-- Table dre_document

CREATE TABLE dre_document
(
 document_id Int NOT NULL,
 name Nvarchar(100) NOT NULL,
 filename Nvarchar(255) NOT NULL,
 comment Nvarchar(max) NULL,
 resource_data_id Int NOT NULL,
 temporal Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dre_document

CREATE INDEX idx_dre_document_1 ON dre_document (resource_data_id)
go

-- Add keys for table dre_document

ALTER TABLE dre_document ADD CONSTRAINT pk_dre_document PRIMARY KEY (document_id)
go

-- Create triggers for table dre_document

CREATE TRIGGER tiu_dre_document
  ON dre_document
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dre_document SET change_date = CURRENT_TIMESTAMP FROM dre_document as entity     INNER JOIN inserted as i ON entity.document_id = i.document_id END
go

-- Table dsy_email

CREATE TABLE dsy_email
(
 email_id Int NOT NULL,
 email_from Varchar(300) NOT NULL,
 email_to Varchar(300) NOT NULL,
 email_cc Varchar(300) NULL,
 email_bcc Varchar(300) NULL,
 subject Varchar(300) NOT NULL,
 body Nvarchar(max) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table dsy_email

ALTER TABLE dsy_email ADD CONSTRAINT pk_dsy_email PRIMARY KEY (email_id)
go

-- Create triggers for table dsy_email

CREATE TRIGGER tiu_dsy_email
  ON dsy_email
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_email SET change_date = CURRENT_TIMESTAMP FROM dsy_email as entity     INNER JOIN inserted as i ON entity.email_id = i.email_id END
go

-- Table dsy_table_sequence

CREATE TABLE dsy_table_sequence
(
 sequence_name Varchar(100) NOT NULL,
 sequence_value Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table dsy_table_sequence

ALTER TABLE dsy_table_sequence ADD CONSTRAINT pk_dsy_table_sequence PRIMARY KEY (sequence_name)
go

-- Create triggers for table dsy_table_sequence

CREATE TRIGGER tiu_dsy_table_sequence
  ON dsy_table_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_table_sequence SET change_date = CURRENT_TIMESTAMP FROM dsy_table_sequence as entity     INNER JOIN inserted as i ON entity.sequence_name = i.sequence_name END
go

-- Table esy_sso_user

CREATE TABLE esy_sso_user
(
 sso_user_id Int NOT NULL,
 sso_user_ident Varchar(30) NOT NULL,
 sso_user_name Varchar(30) NOT NULL,
 user_id Int NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 dealer_number Varchar(10) NULL,
 email Varchar(100) NULL,
 phone Varchar(20) NULL,
 position_code Varchar(30) NULL,
 position_name Nvarchar(50) NULL,
 active Bit NOT NULL,
 sso_user_created_at Datetime2(3) NULL,
 sso_user_changed_at Datetime2(3) NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table esy_sso_user

CREATE INDEX idx_esy_sso_user_1 ON esy_sso_user (user_id)
go

-- Add keys for table esy_sso_user

ALTER TABLE esy_sso_user ADD CONSTRAINT pk_esy_sso_user PRIMARY KEY (sso_user_id)
go

ALTER TABLE esy_sso_user ADD CONSTRAINT ak_esy_sso_user_1 UNIQUE (sso_user_ident)
go

-- Create triggers for table esy_sso_user

CREATE TRIGGER tiu_esy_sso_user
  ON esy_sso_user
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_sso_user SET change_date = CURRENT_TIMESTAMP FROM esy_sso_user as entity     INNER JOIN inserted as i ON entity.sso_user_id = i.sso_user_id END
go

-- Table lsy_region

CREATE TABLE lsy_region
(
 region_id Int NOT NULL,
 region_code Varchar(30) NOT NULL,
 region_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table lsy_region

ALTER TABLE lsy_region ADD CONSTRAINT pk_lsy_region PRIMARY KEY (region_id)
go

ALTER TABLE lsy_region ADD CONSTRAINT ak_lsy_region_1 UNIQUE (region_code)
go

-- Create triggers for table lsy_region

CREATE TRIGGER tiu_lsy_region
  ON lsy_region
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_region SET change_date = CURRENT_TIMESTAMP FROM lsy_region as entity     INNER JOIN inserted as i ON entity.region_id = i.region_id END
go

-- Table lsy_external_system

CREATE TABLE lsy_external_system
(
 external_system_id Int NOT NULL,
 external_system_code Varchar(30) NOT NULL,
 external_system_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table lsy_external_system

ALTER TABLE lsy_external_system ADD CONSTRAINT pk_lsy_external_system PRIMARY KEY (external_system_id)
go

ALTER TABLE lsy_external_system ADD CONSTRAINT ak_lsy_external_system_1 UNIQUE (external_system_code)
go

-- Create triggers for table lsy_external_system

CREATE TRIGGER tiu_lsy_external_system
  ON lsy_external_system
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_external_system SET change_date = CURRENT_TIMESTAMP FROM lsy_external_system as entity     INNER JOIN inserted as i ON entity.external_system_id = i.external_system_id END
go

-- Table dsy_external_system_log

CREATE TABLE dsy_external_system_log
(
 external_system_log_id Int NOT NULL,
 external_system_id Int NOT NULL,
 operation_type Char(1) NOT NULL
        CONSTRAINT external_system_operation_type_check CHECK (operation_type in ('I', 'E')),
 performed_by Int NOT NULL,
 performed_at Datetime2(3) NOT NULL,
 processed_record_count Int NULL,
 document_id Int NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_external_system_log

CREATE INDEX idx_dsy_external_system_log_1 ON dsy_external_system_log (external_system_id)
go

CREATE INDEX idx_dsy_external_system_log_2 ON dsy_external_system_log (performed_by)
go

CREATE INDEX idx_dsy_external_system_log_3 ON dsy_external_system_log (document_id)
go

-- Add keys for table dsy_external_system_log

ALTER TABLE dsy_external_system_log ADD CONSTRAINT pk_dsy_external_system_log PRIMARY KEY (external_system_log_id)
go

-- Create triggers for table dsy_external_system_log

CREATE TRIGGER tiu_dsy_external_system_log
  ON dsy_external_system_log
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_external_system_log SET change_date = CURRENT_TIMESTAMP FROM dsy_external_system_log as entity     INNER JOIN inserted as i ON entity.external_system_log_id = i.external_system_log_id END
go

-- Table lsy_system_message

CREATE TABLE lsy_system_message
(
 system_message_id Int NOT NULL,
 system_message_code Varchar(30) NOT NULL,
 system_message_type Char(1) NOT NULL
        CONSTRAINT system_message_type_check CHECK (system_message_type in ('D', 'P')),
 active Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table lsy_system_message

ALTER TABLE lsy_system_message ADD CONSTRAINT pk_lsy_system_message PRIMARY KEY (system_message_id)
go

ALTER TABLE lsy_system_message ADD CONSTRAINT ak_lsy_system_message_1 UNIQUE (system_message_code)
go

-- Create triggers for table lsy_system_message

CREATE TRIGGER tiu_lsy_system_message
  ON lsy_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_system_message SET change_date = CURRENT_TIMESTAMP FROM lsy_system_message as entity     INNER JOIN inserted as i ON entity.system_message_id = i.system_message_id END
go

-- Table dsy_user_system_message

CREATE TABLE dsy_user_system_message
(
 user_system_message_id Int NOT NULL,
 system_message_id Int NOT NULL,
 user_id Int NOT NULL,
 confirmed_at Datetime2(3) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_user_system_message

CREATE INDEX idx_dsy_user_system_message_1 ON dsy_user_system_message (system_message_id)
go

CREATE INDEX idx_dsy_user_system_message_2 ON dsy_user_system_message (user_id)
go

-- Add keys for table dsy_user_system_message

ALTER TABLE dsy_user_system_message ADD CONSTRAINT pk_dsy_user_system_message PRIMARY KEY (user_system_message_id)
go

ALTER TABLE dsy_user_system_message ADD CONSTRAINT ak_dsy_use_system_message_1 UNIQUE (system_message_id,user_id)
go

-- Create triggers for table dsy_user_system_message

CREATE TRIGGER tiu_dsy_user_system_message
  ON dsy_user_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_system_message SET change_date = CURRENT_TIMESTAMP FROM dsy_user_system_message as entity     INNER JOIN inserted as i ON entity.user_system_message_id = i.user_system_message_id END
go

-- Table dsy_user_session

CREATE TABLE dsy_user_session
(
 user_session_id Int NOT NULL,
 user_id Int NOT NULL,
 user_role_def_id Int NOT NULL,
 dealer_id Int NULL,
 login_date Datetime2(3) NOT NULL,
 last_activity_at Datetime2(3) NOT NULL,
 logout_date Datetime2(3) NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dsy_user_session_1 CHECK ((logout_date is null) or (logout_date >= last_activity_at) )
)
go

-- Create indexes for table dsy_user_session

CREATE INDEX idx_dsy_user_session_1 ON dsy_user_session (user_id)
go

CREATE INDEX idx_dsy_user_session_2 ON dsy_user_session (user_role_def_id)
go

CREATE INDEX idx_dsy_user_session_3 ON dsy_user_session (dealer_id)
go

-- Add keys for table dsy_user_session

ALTER TABLE dsy_user_session ADD CONSTRAINT pk_dsy_user_session PRIMARY KEY (user_session_id)
go

-- Create triggers for table dsy_user_session

CREATE TRIGGER tiu_dsy_user_session
  ON dsy_user_session
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_session SET change_date = CURRENT_TIMESTAMP FROM dsy_user_session as entity     INNER JOIN inserted as i ON entity.user_session_id = i.user_session_id END
go

-- Table lsy_system_message_user_role

CREATE TABLE lsy_system_message_user_role
(
 system_message_user_role_id Int NOT NULL,
 system_message_id Int NOT NULL,
 user_role_def_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table lsy_system_message_user_role

CREATE INDEX idx_lsy_system_message_user_role_1 ON lsy_system_message_user_role (system_message_id)
go

CREATE INDEX idx_lsy_system_message_user_role_2 ON lsy_system_message_user_role (user_role_def_id)
go

-- Add keys for table lsy_system_message_user_role

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT pk_lsy_system_message_user_role PRIMARY KEY (system_message_user_role_id)
go

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT ak_lsy_system_message_user_role_1 UNIQUE (system_message_id,user_role_def_id)
go

-- Create triggers for table lsy_system_message_user_role

CREATE TRIGGER tiu_lsy_system_message_user_role
  ON lsy_system_message_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_system_message_user_role SET change_date = CURRENT_TIMESTAMP FROM lsy_system_message_user_role as entity     INNER JOIN inserted as i ON entity.system_message_user_role_id = i.system_message_user_role_id END
go

-- Table dsy_user_region

CREATE TABLE dsy_user_region
(
 user_region_id Int NOT NULL,
 user_id Int NOT NULL,
 region_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table dsy_user_region

CREATE INDEX idx_dsy_user_region_1 ON dsy_user_region (user_id)
go

CREATE INDEX idx_dsy_user_region_2 ON dsy_user_region (region_id)
go

-- Add keys for table dsy_user_region

ALTER TABLE dsy_user_region ADD CONSTRAINT pk_dsy_user_region PRIMARY KEY (user_region_id)
go

ALTER TABLE dsy_user_region ADD CONSTRAINT ak_dsy_user_region_1 UNIQUE (user_id,region_id)
go

-- Create triggers for table dsy_user_region

CREATE TRIGGER tiu_dsy_user_region
  ON dsy_user_region
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dsy_user_region SET change_date = CURRENT_TIMESTAMP FROM dsy_user_region as entity     INNER JOIN inserted as i ON entity.user_region_id = i.user_region_id END
go

-- Table esy_sso_user_role_def

CREATE TABLE esy_sso_user_role_def
(
 sso_user_role_def_id Int NOT NULL,
 user_role_code Varchar(30) NOT NULL,
 user_role_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Add keys for table esy_sso_user_role_def

ALTER TABLE esy_sso_user_role_def ADD CONSTRAINT pk_esy_sso_user_role_def PRIMARY KEY (sso_user_role_def_id)
go

ALTER TABLE esy_sso_user_role_def ADD CONSTRAINT ak_esy_sso_user_role_def_1 UNIQUE (user_role_code)
go

-- Create triggers for table esy_sso_user_role_def

CREATE TRIGGER tiu_esy_sso_user_role_def
  ON esy_sso_user_role_def
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_sso_user_role_def SET change_date = CURRENT_TIMESTAMP FROM esy_sso_user_role_def as entity     INNER JOIN inserted as i ON entity.sso_user_role_def_id = i.sso_user_role_def_id END
go

-- Table esy_sso_user_role

CREATE TABLE esy_sso_user_role
(
 sso_user_role_id Int NOT NULL,
 sso_user_id Int NOT NULL,
 sso_user_role_def_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

-- Create indexes for table esy_sso_user_role

CREATE INDEX idx_esy_sso_user_role_1 ON esy_sso_user_role (sso_user_id)
go

CREATE INDEX idx_esy_sso_user_role_2 ON esy_sso_user_role (sso_user_role_def_id)
go

-- Add keys for table esy_sso_user_role

ALTER TABLE esy_sso_user_role ADD CONSTRAINT pk_esy_sso_user_role PRIMARY KEY (sso_user_role_id)
go

ALTER TABLE esy_sso_user_role ADD CONSTRAINT ak_esy_sso_user_role_1 UNIQUE (sso_user_id,sso_user_role_def_id)
go

-- Create triggers for table esy_sso_user_role

CREATE TRIGGER tiu_esy_sso_user_role
  ON esy_sso_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_sso_user_role SET change_date = CURRENT_TIMESTAMP FROM esy_sso_user_role as entity     INNER JOIN inserted as i ON entity.sso_user_role_id = i.sso_user_role_id END
go

-- Create procedures section -------------------------------------------------

CREATE PROCEDURE sp_UpdateUserReferences
@aSourceUserId Int,
@aTargetUserId Int
AS
BEGIN

    declare @col1 nvarchar(30)
    declare @col2 nvarchar(30)
    set @col1 = 'create_user_id'
    set @col2 = 'change_user_id'
    
    declare @tbl nvarchar(100)
    declare @isCol1 bit
    declare @isCol2 bit
    declare @q nvarchar(100)

    declare c cursor for (
        SELECT cols.TABLE_NAME, 
            CASE WHEN cols.COLUMN_NAME = @col1 THEN 1 ELSE 0 END,
            CASE WHEN cols.COLUMN_NAME = @col2 THEN 1 ELSE 0 END
        FROM INFORMATION_SCHEMA.COLUMNS as cols
        WHERE cols.COLUMN_NAME IN (@col1, @col2)
            AND cols.TABLE_NAME NOT LIKE '%_sequence' 
            AND cols.TABLE_NAME NOT LIKE 'v_%'
    )
        
    open c
    fetch next from c into @tbl, @isCol1, @isCol2
    while @@FETCH_STATUS = 0 begin
        IF @isCol1 = 1 begin
            SET @q = 'UPDATE ' + @tbl 
                + ' SET ' + @col1 + ' = ' + CAST(@aTargetUserId AS nvarchar(30))
                + ' WHERE ' + @col1 + ' = ' + CAST(@aSourceUserId AS nvarchar(30))
            EXEC(@q)
        end
        IF @isCol2 = 1 begin
            SET @q = 'UPDATE ' + @tbl 
                + ' SET ' + @col2 + ' = ' + CAST(@aTargetUserId AS nvarchar(30))
                + ' WHERE ' + @col2 + ' = ' + CAST(@aSourceUserId AS nvarchar(30))
            EXEC(@q)
        end
        fetch next from c into @tbl, @isCol1, @isCol2
    end
    close c
    deallocate c
    
END

go

-- Create functions section -------------------------------------------------

CREATE FUNCTION resolveDisplayName (@aFirstName NVarChar(50), 
@aLastName NVarChar(50))
RETURNS NVarChar (100)
begin
  declare @locName NVarChar(100);

  if (@aFirstName is null) and (@aLastName is null) begin
    return null;
  end;
  
  SET @locName = rtrim(ltrim(@aFirstName));
  
  if (@locName <> '') begin
    SET @locName = @locName + ' ';
  end; 
  if (@aLastName is not null) begin
    SET @locName = coalesce(@locName, '') + rtrim(ltrim(@aLastName));
  end;  
  SET @locName = rtrim(ltrim(@locName));
  
  return @locName;
end;

go

CREATE FUNCTION resolveQuarterMonths (@aDate datetime)
RETURNS @monthTable table (month int)
BEGIN
 DECLARE @offset int; 
  DECLARE @quarter int; 

  SET @quarter = DATEPART(QUARTER, @aDate) - 1;

  insert @monthTable select (@quarter*3) + 1;
  insert @monthTable select (@quarter*3) + 2;
  insert @monthTable select (@quarter*3) + 3;

  RETURN; 
END
go

-- Create relationships section ------------------------------------------------- 

ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_role ADD CONSTRAINT rel_dsy_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_1 FOREIGN KEY (district_id) REFERENCES lsy_district (district_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_district ADD CONSTRAINT rel_dsy_user_sales_area_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_district ADD CONSTRAINT rel_dsy_user_sales_area_2 FOREIGN KEY (district_id) REFERENCES lsy_district (district_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dre_document ADD CONSTRAINT rel_dre_document_1 FOREIGN KEY (resource_data_id) REFERENCES dre_resource_data (resource_data_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_2 FOREIGN KEY (main_dealer_id) REFERENCES dsy_dealer (dealer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE esy_sso_user ADD CONSTRAINT rel_esy_sso_user_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE lsy_district ADD CONSTRAINT rel_lsy_district_1 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_2 FOREIGN KEY (performed_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT rel_dsy_external_system_log_3 FOREIGN KEY (document_id) REFERENCES dre_document (document_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_session ADD CONSTRAINT rel_dsy_user_session_3 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_region ADD CONSTRAINT rel_dsy_user_region_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user_region ADD CONSTRAINT rel_dsy_user_region_2 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE esy_sso_user_role ADD CONSTRAINT rel_esy_sso_user_role_1 FOREIGN KEY (sso_user_id) REFERENCES esy_sso_user (sso_user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE esy_sso_user_role ADD CONSTRAINT rel_esy_sso_user_role_2 FOREIGN KEY (sso_user_role_def_id) REFERENCES esy_sso_user_role_def (sso_user_role_def_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

ALTER TABLE dsy_user ADD CONSTRAINT rel_dsy_user_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go



