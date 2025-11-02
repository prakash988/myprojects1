/*
Created: 26.8.2013
Modified: 28.8.2013
Model: PSA Fleet Sales (1.0.1.1)
Database: MS SQL Server 2008
*/

-- Create tables section -------------------------------------------------

-- Table dsy_user

CREATE TABLE [dsy_user]
(
 [user_id] Int NOT NULL,
 [login_name] Nvarchar(50) NOT NULL,
 [password] Nvarchar(50) NOT NULL,
 [first_name] Nvarchar(30) NOT NULL,
 [last_name] Nvarchar(50) NOT NULL,
 [email] Varchar(100) NULL,
 [visible] Bit NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table dsy_user

ALTER TABLE [dsy_user] ADD CONSTRAINT [pk_dsy_user] PRIMARY KEY ([user_id])
go

ALTER TABLE [dsy_user] ADD CONSTRAINT [ak_dsy_user_1] UNIQUE ([login_name])
go

-- Table lsy_user_role_def

CREATE TABLE [lsy_user_role_def]
(
 [user_role_def_id] Int NOT NULL,
 [user_role_code] Varchar(30) NOT NULL,
 [user_role_name] Nvarchar(50) NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table lsy_user_role_def

ALTER TABLE [lsy_user_role_def] ADD CONSTRAINT [pk_lsy_user_role_def] PRIMARY KEY ([user_role_def_id])
go

ALTER TABLE [lsy_user_role_def] ADD CONSTRAINT [ak_lsy_user_role_def_1] UNIQUE ([user_role_code])
go

-- Table lsy_mandant

CREATE TABLE [lsy_mandant]
(
 [mandant_id] Int NOT NULL,
 [mandant_code] Varchar(30) NOT NULL,
 [mandant_name] Nvarchar(50) NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table lsy_mandant

ALTER TABLE [lsy_mandant] ADD CONSTRAINT [pk_lsy_mandant] PRIMARY KEY ([mandant_id])
go

ALTER TABLE [lsy_mandant] ADD CONSTRAINT [ak_lsy_mandant_1] UNIQUE ([mandant_code])
go

-- Table dsy_user_role

CREATE TABLE [dsy_user_role]
(
 [user_role_id] Int NOT NULL,
 [user_id] Int NOT NULL,
 [user_role_def_id] Int NOT NULL,
 [mandant_id] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_user_role

CREATE INDEX [idx_dsy_user_role_1] ON [dsy_user_role] ([user_id])
go

CREATE INDEX [idx_dsy_user_role_2] ON [dsy_user_role] ([user_role_def_id])
go

CREATE INDEX [idx_dsy_user_role_3] ON [dsy_user_role] ([mandant_id])
go

-- Add keys for table dsy_user_role

ALTER TABLE [dsy_user_role] ADD CONSTRAINT [pk_dsy_user_role] PRIMARY KEY ([user_role_id])
go

ALTER TABLE [dsy_user_role] ADD CONSTRAINT [ak_dsy_user_role_1] UNIQUE ([user_id],[mandant_id])
go

-- Table dsy_dealer

CREATE TABLE [dsy_dealer]
(
 [dealer_id] Int NOT NULL,
 [dealer_number] Varchar(10) NOT NULL,
 [mandant_id] Int NOT NULL,
 [dealer_name] Nvarchar(100) NULL,
 [street] Nvarchar(50) NULL,
 [street_number] Varchar(10) NULL,
 [city] Nvarchar(50) NULL,
 [zip] Varchar(10) NULL,
 [phone] Varchar(20) NULL,
 [fax] Varchar(20) NULL,
 [email] Varchar(100) NULL,
 [sales_area_id] Int NULL,
 [sales_contract] Bit NOT NULL,
 [service_contract] Bit NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_dealer

CREATE INDEX [idx_dsy_dealer_1] ON [dsy_dealer] ([sales_area_id])
go

CREATE INDEX [idx_dsy_dealer_2] ON [dsy_dealer] ([mandant_id])
go

-- Add keys for table dsy_dealer

ALTER TABLE [dsy_dealer] ADD CONSTRAINT [pk_dsy_dealer] PRIMARY KEY ([dealer_id])
go

ALTER TABLE [dsy_dealer] ADD CONSTRAINT [ak_dsy_dealer_1] UNIQUE ([dealer_number],[mandant_id])
go

-- Table lsy_sales_area

CREATE TABLE [lsy_sales_area]
(
 [sales_area_id] Int NOT NULL,
 [sales_area_code] Varchar(30) NOT NULL,
 [sales_area_name] Nvarchar(50) NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table lsy_sales_area

ALTER TABLE [lsy_sales_area] ADD CONSTRAINT [pk_lsy_sales_area] PRIMARY KEY ([sales_area_id])
go

ALTER TABLE [lsy_sales_area] ADD CONSTRAINT [ak_lsy_sales_area_1] UNIQUE ([sales_area_code])
go

-- Table dsy_user_sales_area

CREATE TABLE [dsy_user_sales_area]
(
 [user_sales_area_id] Int NOT NULL,
 [user_id] Int NOT NULL,
 [sales_area_id] Int NOT NULL,
 [mandant_id] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_user_sales_area

CREATE INDEX [idx_dsy_user_sales_area_1] ON [dsy_user_sales_area] ([user_id])
go

CREATE INDEX [idx_dsy_user_sales_area_2] ON [dsy_user_sales_area] ([sales_area_id])
go

CREATE INDEX [idx_dsy_user_sales_area_3] ON [dsy_user_sales_area] ([mandant_id])
go

-- Add keys for table dsy_user_sales_area

ALTER TABLE [dsy_user_sales_area] ADD CONSTRAINT [pk_dsy_user_sales_area] PRIMARY KEY ([user_sales_area_id])
go

ALTER TABLE [dsy_user_sales_area] ADD CONSTRAINT [ak_dsy_user_sales_area_1] UNIQUE ([user_id],[sales_area_id],[mandant_id])
go

-- Table dsy_dealer_person

CREATE TABLE [dsy_dealer_person]
(
 [dealer_person_id] Int NOT NULL,
 [dealer_id] Int NOT NULL,
 [person_ident] Varchar(30) NOT NULL,
 [salutation] Nvarchar(10) NULL,
 [first_name] Nvarchar(30) NOT NULL,
 [last_name] Nvarchar(50) NOT NULL,
 [email] Varchar(100) NULL,
 [phone] Varchar(20) NULL,
 [valid_since] Datetime2(3) NULL,
 [valid_until] Datetime2(3) NULL,
 [birthday] Date NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_dealer_person

CREATE INDEX [idx_dsy_dealer_person_1] ON [dsy_dealer_person] ([dealer_id])
go


go

-- Add keys for table dsy_dealer_person

ALTER TABLE [dsy_dealer_person] ADD CONSTRAINT [pk_dsy_dealer_person] PRIMARY KEY ([dealer_person_id])
go

ALTER TABLE [dsy_dealer_person] ADD CONSTRAINT [ak_dsy_dealer_person_1] UNIQUE ([person_ident],[dealer_id])
go

-- Table dre_resource_data

CREATE TABLE [dre_resource_data]
(
 [resource_data_id] Int NOT NULL,
 [bin_resource_data] Varbinary(max) NULL,
 [text_resource_data] Ntext NULL,
 [resource_data_format_type] Char(1) NOT NULL
        CONSTRAINT [resource_data_format_type_check] CHECK (resource_data_format_type in ('B', 'Z')),
 [data_size] Int NOT NULL,
 [stored_data_size] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table dre_resource_data

ALTER TABLE [dre_resource_data] ADD CONSTRAINT [pk_dre_resource_data] PRIMARY KEY ([resource_data_id])
go

-- Table dre_document

CREATE TABLE [dre_document]
(
 [document_id] Int NOT NULL,
 [name] Nvarchar(100) NOT NULL,
 [filename] Nvarchar(255) NOT NULL,
 [comment] Ntext NULL,
 [resource_data_id] Int NOT NULL,
 [temporal] Bit NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dre_document

CREATE INDEX [idx_dre_document_1] ON [dre_document] ([resource_data_id])
go

-- Add keys for table dre_document

ALTER TABLE [dre_document] ADD CONSTRAINT [pk_dre_document] PRIMARY KEY ([document_id])
go

-- Table dsy_news

CREATE TABLE [dsy_news]
(
 [news_id] Int NOT NULL,
 [mandant_id] Int NOT NULL,
 [title] Nvarchar(100) NOT NULL,
 [description] Text NOT NULL,
 [active] Bit NOT NULL,
 [valid_since] Datetime2(3) NOT NULL,
 [valid_until] Datetime2(3) NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_news

CREATE INDEX [idx_dsy_news_1] ON [dsy_news] ([mandant_id])
go

-- Add keys for table dsy_news

ALTER TABLE [dsy_news] ADD CONSTRAINT [pk_dsy_news] PRIMARY KEY ([news_id])
go

-- Table dsy_news_document

CREATE TABLE [dsy_news_document]
(
 [news_document_id] Int NOT NULL,
 [news_id] Int NOT NULL,
 [document_id] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_news_document

CREATE INDEX [idx_dsy_news_document_1] ON [dsy_news_document] ([news_id])
go

CREATE INDEX [idx_dsy_news_document_2] ON [dsy_news_document] ([document_id])
go

-- Add keys for table dsy_news_document

ALTER TABLE [dsy_news_document] ADD CONSTRAINT [pk_dsy_news_document] PRIMARY KEY ([news_document_id])
go

-- Table dsy_news_user_role

CREATE TABLE [dsy_news_user_role]
(
 [news_user_role_id] Int NOT NULL,
 [news_id] Int NOT NULL,
 [user_role_def_id] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_news_user_role

CREATE INDEX [idx_dsy_news_user_role_1] ON [dsy_news_user_role] ([news_id])
go

CREATE INDEX [idx_dsy_news_user_role_2] ON [dsy_news_user_role] ([user_role_def_id])
go

-- Add keys for table dsy_news_user_role

ALTER TABLE [dsy_news_user_role] ADD CONSTRAINT [pk_dsy_news_user_role] PRIMARY KEY ([news_user_role_id])
go

-- Table dsy_system_configuration

CREATE TABLE [dsy_system_configuration]
(
 [system_configuration_id] Int NOT NULL,
 [mandant_id] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Create indexes for table dsy_system_configuration

CREATE UNIQUE INDEX [uidx_dsy_system_configuration_1] ON [dsy_system_configuration] ([mandant_id])
go

-- Add keys for table dsy_system_configuration

ALTER TABLE [dsy_system_configuration] ADD CONSTRAINT [pk_dsy_system_configuration] PRIMARY KEY ([system_configuration_id])
go

-- Table dsy_email

CREATE TABLE [dsy_email]
(
 [email_id] Int NOT NULL,
 [email_from] Varchar(300) NOT NULL,
 [email_to] Varchar(300) NOT NULL,
 [email_cc] Varchar(300) NULL,
 [email_bcc] Varchar(300) NULL,
 [subject] Varchar(300) NOT NULL,
 [body] Text NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table dsy_email

ALTER TABLE [dsy_email] ADD CONSTRAINT [pk_dsy_email] PRIMARY KEY ([email_id])
go


-- Table dsy_table_sequence

CREATE TABLE [dsy_table_sequence]
(
 [sequence_name] Varchar(100) NOT NULL,
 [sequence_value] Int NOT NULL,
 [create_date] Datetime2(3) NULL,
 [create_user_id] Int NULL,
 [change_date] Datetime2(3) NULL,
 [change_user_id] Int NULL
)
go

-- Add keys for table dsy_table_sequence

ALTER TABLE [dsy_table_sequence] ADD CONSTRAINT [pk_dsy_table_sequence] PRIMARY KEY ([sequence_name])
go


-- Create views section -------------------------------------------------

CREATE VIEW [v_news_for_grid]
 AS
  select
  n.news_id as news_id,
  n.mandant_id as mandant_id,
  n.title as title,
  n.description as description,
  n.active as active,
  n.valid_since as valid_since,
  n.valid_until as valid_until,
  case when d.document_id is null then 0 else 1 end as is_document_attached,
  d.name as document_name
  
from dsy_news n
     left outer join dsy_news_document nd on (nd.news_id = n.news_id)
     left outer join dre_document d on (d.document_id = nd.document_id)
go

-- Create relationships section ------------------------------------------------- 

ALTER TABLE [dsy_user_role] ADD CONSTRAINT [rel_dsy_user_role_1] FOREIGN KEY ([user_id]) REFERENCES [dsy_user] ([user_id])
go

ALTER TABLE [dsy_user_role] ADD CONSTRAINT [rel_dsy_user_role_2] FOREIGN KEY ([user_role_def_id]) REFERENCES [lsy_user_role_def] ([user_role_def_id])
go

ALTER TABLE [dsy_user_role] ADD CONSTRAINT [rel_dsy_user_role_3] FOREIGN KEY ([mandant_id]) REFERENCES [lsy_mandant] ([mandant_id])
go

ALTER TABLE [dsy_dealer] ADD CONSTRAINT [rel_dsy_dealer_1] FOREIGN KEY ([sales_area_id]) REFERENCES [lsy_sales_area] ([sales_area_id])
go

ALTER TABLE [dsy_dealer] ADD CONSTRAINT [rel_dsy_dealer_2] FOREIGN KEY ([mandant_id]) REFERENCES [lsy_mandant] ([mandant_id])
go

ALTER TABLE [dsy_user_sales_area] ADD CONSTRAINT [rel_dsy_user_sales_area_1] FOREIGN KEY ([user_id]) REFERENCES [dsy_user] ([user_id])
go

ALTER TABLE [dsy_user_sales_area] ADD CONSTRAINT [rel_dsy_user_sales_area_2] FOREIGN KEY ([sales_area_id]) REFERENCES [lsy_sales_area] ([sales_area_id])
go

ALTER TABLE [dsy_dealer_person] ADD CONSTRAINT [rel_dsy_dealer_person_1] FOREIGN KEY ([dealer_id]) REFERENCES [dsy_dealer] ([dealer_id])
go

ALTER TABLE [dre_document] ADD CONSTRAINT [rel_dre_document_1] FOREIGN KEY ([resource_data_id]) REFERENCES [dre_resource_data] ([resource_data_id])
go

ALTER TABLE [dsy_user_sales_area] ADD CONSTRAINT [rel_dsy_user_sales_area_3] FOREIGN KEY ([mandant_id]) REFERENCES [lsy_mandant] ([mandant_id])
go

ALTER TABLE [dsy_news] ADD CONSTRAINT [rel_dsy_news_1] FOREIGN KEY ([mandant_id]) REFERENCES [lsy_mandant] ([mandant_id])
go

ALTER TABLE [dsy_news_document] ADD CONSTRAINT [rel_dsy_news_document_1] FOREIGN KEY ([news_id]) REFERENCES [dsy_news] ([news_id])
go

ALTER TABLE [dsy_news_document] ADD CONSTRAINT [rel_dsy_news_document_2] FOREIGN KEY ([document_id]) REFERENCES [dre_document] ([document_id])
go

ALTER TABLE [dsy_news_user_role] ADD CONSTRAINT [rel_dsy_news_user_role_1] FOREIGN KEY ([news_id]) REFERENCES [dsy_news] ([news_id])
go

ALTER TABLE [dsy_news_user_role] ADD CONSTRAINT [rel_dsy_news_user_role_2] FOREIGN KEY ([user_role_def_id]) REFERENCES [lsy_user_role_def] ([user_role_def_id])
go

ALTER TABLE [dsy_system_configuration] ADD CONSTRAINT [rel_dsy_system_configuration_1] FOREIGN KEY ([mandant_id]) REFERENCES [lsy_mandant] ([mandant_id])
go



