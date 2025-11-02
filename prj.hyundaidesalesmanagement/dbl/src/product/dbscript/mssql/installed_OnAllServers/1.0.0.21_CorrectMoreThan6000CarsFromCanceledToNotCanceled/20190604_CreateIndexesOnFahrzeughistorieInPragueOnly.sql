CREATE INDEX [I_IMP_FAHRZEUGHISTORIE_BESTELLNUMMER] ON [imp].[Fahrzeughistorie]
(
	[Bestellnummer] ASC
)
GO

CREATE INDEX [I_IMP_FAHRZEUGHISTORIE_KEY_BESTELLNUMMER_VIN_KEY_FACTOR] ON [imp].[Fahrzeughistorie]
(
	[Bestellnummer] ASC,
	[VIN] ASC,
	[Key Factor] ASC
)
GO

CREATE INDEX [I_IMP_FAHRZEUGHISTORIE_KEY_FACTOR] ON [imp].[Fahrzeughistorie]
(
	[Key Factor] ASC
)
GO

CREATE INDEX [I_IMP_FAHRZEUGHISTORIE_VIN] ON [imp].[Fahrzeughistorie]
(
	[VIN] ASC
)
GO


