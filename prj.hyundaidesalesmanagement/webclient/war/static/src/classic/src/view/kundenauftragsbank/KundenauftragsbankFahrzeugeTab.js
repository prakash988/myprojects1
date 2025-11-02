Ext.define('HDSM.view.kundenauftragsbank.KundenauftragsbankFahrzeugeTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmKundenauftragsbankFahrzeugeTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill'
	],

	uses: [
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewItemOTOModel',
		'HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel',
		'HDSM.view.kundenauftragsbank.KundenauftragsbankFahrzeugeTabController',
		'HDSM.view.kundenauftragsbank.KundenauftragsbankFahrzeugeTabViewModel'
	],

	viewModel: { type: 'hdsmKundenauftragsbankFahrzeugeTabViewModel' },
	controller: 'hdsmKundenauftragsbankFahrzeugeTabViewModel',

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_KUNDENAUFTRAGSBANK_FAHRZEUGE,

	bbar: [
		'->'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: null,
			bind: {
				store: '{kundenauftragsbankGridStore}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewOTOModel.metadata.kundenauftragsbankFahrzeugeListExportPermissionLevel.name
			},
			flex: 1,
			columns: function () {
				const metaData = HDSM.modelGen.kundenauftragsbank.KundenauftragsbankFahrzeugeBrowseViewItemOTOModel.metadata,
					getCol = function (config) {
						config.tooltip = config.tooltip || config.text;
						return BC.utils.ClassicGridUtils.getColumnByType(config);
					};

				return [

					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_HAUPT_HDL_NR_,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_AKT__HDL_NR__DES_HAUPTSTANDORTS__STATISTIK__IM_AKTUELLEN_JAHR,
						metadata: metaData.hauptHdlNr
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_DISTRIKT,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_DISTRIKT_DES_AKTUELLEN_HANDLERS,
						metadata: metaData.distrikt
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FGN,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_FAHRGESTELLNUMMER,
						metadata: metaData.fgn
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_HDL_NR__STANDORT,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_AKT__HDL_NR__DES_STANDORTS,
						metadata: metaData.hdlNr
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_HDL_NAME,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_AKT__HDL_NAME_DES_STANDORTS,
						metadata: metaData.hdlName
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_BESTELL_NR_,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_BESTELLNUMMER,
						metadata: metaData.bestellNr
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FSC_CODE,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_FREISCHALTCODE,
						metadata: metaData.fscCode
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_MODELL,
						metadata: metaData.modell
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_MODELLBEZEICHNUNG,
						metadata: metaData.modellbezeichnung
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FARBE,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_AUSSENFARBE,
						metadata: metaData.farbe
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_ENDKUNDEN_NAME,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_NAME_DES_ENDKUNDEN,
						metadata: metaData.endkundenName
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_KAUFVERTRAGSDATUM,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_KAUFVERTRAGSDATUM,
						metadata: metaData.kdVertragsdatum
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_KAUFVERTRAGSART,
						tooltip:  HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_KAUFVERTRAGSART,
						metadata: metaData.kdVertragsart
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_ZULASSUNG_HDL_NR_,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_HDL_NR__DES_ZULASSUNGSHANDLERS,
						metadata: metaData.zulassungHdlNr
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_GEPLANTES_ERSTZULASSUNGSDATUM,
						metadata: metaData.geplantesErstzulassungsdatum
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FZG__STATUS,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FZG__STATUS,
						metadata: metaData.produktionsstatus
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_ZULASSUNGSTYP,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_ZULASSUNGSTYP_DER_ERSTZULASSUNG,
						metadata: metaData.zulassungstyp
					}),
					getCol({
						text:  HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FAKTURA_DATUM,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_FAKTURA_DATUM,
						metadata: metaData.fakturiertAm
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_LIEFERDATUM,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_LIEFERDATUM,
						metadata: metaData.ankunftHdlAm
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_STANDTAGE_SEIT_FAKTURIERUNG,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_STANDTAGE_GEMESSEN_SEIT_FAKTURIERUNG,
						metadata: metaData.standtageSeitFakturierung,
						renderer: 'standtageSeitFakturierungRenderer'
					}),

					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_ZULASSUNGSDATUM,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_ZULASSUNGSDATUM,
						metadata: metaData.zulassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_ZULASSUNG_ERFASST_AM,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_ZULASSUNG_ERFASST_AM,
						metadata: metaData.zulassungErfasstAm
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_STANDTAGE_SEIT_LIEFERUNG,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_STANDTAGE_SEIT_LIEFERUNG,
						metadata: metaData.standtageSeitLieferung
					}),
				]
			}
		}
	]
});
