CREATE TABLE [imp].[Fahrzeughistorie](
	[Bestellnummer] [nvarchar](10) NULL,
	[VIN] [nvarchar](17) NULL,
	[Key Factor] [nvarchar](5) NOT NULL,
	[Händler] [int] NULL,
	[Datum] [date] NOT NULL,
	[Menge] [numeric](15, 3) NULL
) ON [PRIMARY]
GO

