/**
 * penetrationsrate FahrzeugeTab Tab
 */
Ext.define('HDSM.view.penetrationsrate.PenetrationsRateFahrzeugeTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmPenetrationsRateFahrzeugeTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.i18n',
		'HDSM.view.penetrationsrate.PenetrationsRateFahrzeugeTabController',
		'HDSM.view.penetrationsrate.PenetrationsRateFahrzeugeTabViewModel'
	],

		uses: [
			'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewItemOTOModel',
			'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel'
		],


		viewModel: { type: 'hdsmPenetrationsRateFahrzeugeTabViewModel' },
	controller: 'hdsmPenetrationsRateFahrzeugeTabController',

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: HDSM.i18n.text.PENETRATIONSRATE.PENETRATIONSRATEFAHRZEUGETAB.TITLE,

	bbar: [
		'->'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: null,
			bind: {
				store: '{penetrationsRateFahrzeugeGridStore}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel.metadata.penetrationsRateFahrzeugeListExportPermissionLevel.name
			},
			flex: 1,
			columns: function () {
				const metaData = HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewItemOTOModel.metadata,
					getCol = function (config) {
						config.tooltip = config.tooltip || config.text;
						return BC.utils.ClassicGridUtils.getColumnByType(config);
					};

				return [
					getCol({
						text: HDSM.i18n.text.DISTRIKT,
						tooltip: HDSM.i18n.text.DISTRIKT,
						metadata: metaData.districtCode
					}),
					getCol({
						text: HDSM.i18n.text.text.common.field.label.HAUPT_HAENDLER_NUMMER,
						tooltip: HDSM.i18n.text.text.common.field.label.HAUPT_HAENDLER_NUMMER,
						metadata: metaData.hauptHaendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_HDL_NR__STANDORT,
						tooltip: HDSM.i18n.text.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANKFAHRZEUGETAB_COLUMN_TOOLTIP_AKT__HDL_NR__DES_STANDORTS,
						metadata: metaData.haendlerNummer
					}),
					getCol({
						text: HDSM.i18n.text.text.common.field.label.HAENDLER_NAME,
						tooltip: HDSM.i18n.text.text.common.field.label.HAENDLER_NAME,
						metadata: metaData.haendlerName
					}),
					getCol({
						text: HDSM.i18n.text.FAHRGESTELLNUMMER,
						tooltip: HDSM.i18n.text.FAHRGESTELLNUMMER,
						metadata: metaData.fgn
					}),
					getCol({
						text: HDSM.i18n.text.MODELL,
						tooltip: HDSM.i18n.text.MODELL,
						metadata: metaData.modellName
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_BANKNAME__HYUNDAI_FINANCE_ODER_HYUNDAI_LEASING_,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_BANKNAME__HYUNDAI_FINANCE_ODER_HYUNDAI_LEASING_,
						metadata: metaData.bankname
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSTYP_CODE,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSTYP_CODE,
						metadata: metaData.endkundeVerkaufstypCode
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSTYP,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSTYP,
						metadata: metaData.endkundeVerkaufstypName
					}),
					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSDATUM,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSDATUM,
						metadata: metaData.endkundeZulassungDatum
					}),

					getCol({
						text: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSERFASSDATUM,
						tooltip: HDSM.i18n.text.PENETRATIONSRATE_PENETRATIONSRATEFAHRZEUGETAB_GRID_COLUMN_ENDKUNDENVERKAUFSERFASSDATUM,
						metadata: metaData.endkundeZulassungErfassungDatum
					})
				]
			}
		}
	]
}
);
