/**
 * Bluelink FahrzeugeTab Tab
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmBluelinkFahrzeugeTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.i18n',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewItemOTOModel',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTabController',
		'HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTabViewModel'
	],


	viewModel: { type: 'hdsmBluelinkFahrzeugeTabViewModel' },
	controller: 'hdsmBluelinkFahrzeugeTabController',

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.TITLE,


	bbar: [
		'->'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: null,
			bind: {
				store: '{bluelinkFahrzeugeGridStore}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel.metadata.bluelinkAktivierungsrateFahrzeugeListExportPermissionLevel.name
			},
			flex: 1,
			columns: function () {
				const metaData = HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewItemOTOModel.metadata,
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
						text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.BLUELINKSTATUS,
						tooltip: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.BLUELINKSTATUS,
						metadata: metaData.bluelinkStatus
					}),
					getCol({
						text: HDSM.i18n.text.MODELL,
						tooltip: HDSM.i18n.text.MODELL,
						metadata: metaData.modellName
					}),
					getCol({
						text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.VERKAUFSTYPCODE,
						tooltip: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.VERKAUFSTYPCODE,
						metadata: metaData.verkaufstypCode
					}),
					getCol({
						text: HDSM.i18n.text.VERKAUFSTYP,
						tooltip: HDSM.i18n.text.VERKAUFSTYP,
						metadata: metaData.verkaufstypName
					}),
					getCol({
						text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.ZULASSUNGERFASSTAMODERENDKUNDENDATUM,
						tooltip: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.ZULASSUNGERFASSTAMODERENDKUNDENDATUM,
						metadata: metaData.zulassungErfassungDatum
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP_CODE,
						tooltip: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP_CODE,
						metadata: metaData.endkundeVerkaufstypCode
					}),
					getCol({
						text: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP,
						tooltip: HDSM.i18n.text.ENDKUNDEN_VERKAUFSTYP,
						metadata: metaData.endkundeVerkaufstypName
					}),
					getCol({
						// text: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.ENDKUNDENVERKAUFSERFASSDATUM,
						// tooltip: HDSM.i18n.text.bluelinkaktivierungsrate.BluelinkFahrzeugeTab.grid.column.ENDKUNDENVERKAUFSERFASSDATUM,
						text: 'Endkundenverkaufserfassdatum',
						tooltip: 'Endkundenverkaufserfassdatum',
						metadata: metaData.endkundenVerkaufserfassDatum
					})
				]
			}
		}
	]
});
