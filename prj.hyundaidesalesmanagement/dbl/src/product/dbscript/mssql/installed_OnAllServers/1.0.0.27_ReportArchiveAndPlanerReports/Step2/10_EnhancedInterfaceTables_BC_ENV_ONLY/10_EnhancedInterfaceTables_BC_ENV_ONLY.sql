--sp_help 'imp.BESTELLUNGEN_TOTAL'


alter table imp.BESTELLUNGEN_TOTAL
add [Auftrag Storniert am] date NULL,
    [Rechnung Storniert am] date NULL,
    [Rücknahme am] date NULL
go

CREATE TABLE [imp].[VERTRAEGE](
	[SAP Nr.] [nvarchar](10) NULL,
	[VID] [int] NULL,
	[Vertragsart] [nvarchar](30) NULL,
	[Aktiv] [nvarchar](1) NULL,
	[Beginn] [date] NULL,
	[Ende] [date] NULL,
	[Bemerkung] [nvarchar](255) NULL,
	[DATE_INS] [datetime] NOT NULL,
	[DATE_UPD] [datetime] NULL,
	[DATE_DEL] [datetime] NULL,
	[DATE_CHG]  AS ([dbo].[fGetDateChange]([DATE_INS],[DATE_UPD],[DATE_DEL]))
) 
GO
