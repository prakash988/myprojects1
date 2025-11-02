-- This script creates the table DOKUMENT.
-- 29.1.2019, Ladislav Nagy
----------------------------------------

begin tran

-- drop table DOKUMENT

-- Table DOKUMENT

CREATE TABLE DOKUMENT
(
 ID_DOKUMENT Int IDENTITY(1,1) NOT NULL,
 NAME Nvarchar(255) NOT NULL,
 ERWEITERUNG Nvarchar(255) NOT NULL,
 DATUM Datetime2(3) NULL,
 DATEI Varbinary(max) NOT NULL,
 IST_TEMPORAL Bit NOT NULL,
 KOMPRESSION_TYP Char(1) NOT NULL
        CONSTRAINT C_DOKUMENT_KOMPRESSION_TYP CHECK (KOMPRESSION_TYP in (
'B', -- Binary / original
'Z'  -- Zip / binary compressed
)
),
 CREATE_DATE Datetime2(3) NULL,
 CREATE_USER Int NULL,
 CHANGE_DATE Datetime2(3) NULL,
 CHANGE_USER Int NULL,
 ROW_VERSION Rowversion NULL
)
go

-- Add keys for table DOKUMENT

ALTER TABLE DOKUMENT ADD CONSTRAINT PK_DOKUMENT PRIMARY KEY (ID_DOKUMENT)
go


commit