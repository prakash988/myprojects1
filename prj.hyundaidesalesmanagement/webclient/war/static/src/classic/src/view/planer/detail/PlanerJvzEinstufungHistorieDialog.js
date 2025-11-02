/**
 * planer einstufung historie dialog
 *
 * @author Ladislav Solana
 * @since 14-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerJvzEinstufungHistorieDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.hdsmPlanerJvzEinstufungHistorieDialog',

	requires: [
		'BC.component.grid.GridPanel',
		'HDSM.i18n',
		'BC.utils.ClassicGridUtils',
		'HDSM.view.planer.detail.PlanerJvzEinstufungHistorieDialogController',
		'HDSM.modelGen.planer.detail.PlanerJvzEinstufungHistorieOTOModel'
	],

	controller: 'hdsmPlanerJvzEinstufungHistorieDialogController',

	autoHeight: true,
	closable: true,
	layout: 'fit',
	modal: true,
	width: 1024,
	maxWidth: 1024,
	maxHeight: 350,
	listeners: {
		render: 'onRender'
	},
	title: HDSM.i18n.text.admin.benutzer.title.JVZ_EINSTUFUNG_HISTORIE,
	form:
		{
			xtype: 'bcGridPanel',
			style: {
				border: '1px solid LightGray'
			},
			hidden: false,
			bind: {
				store: '{historieGridStore}',
			},
			columns: function () {
				/**
				 * @type {HDSM.planer.detail.PlanerJvzEinstufungHistorieOTO}
				 */
				const metaData = HDSM.modelGen.planer.detail.PlanerJvzEinstufungHistorieOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					getCol({
						flex: 0.25,
						metadata: metaData.idJvzEinstufung,
					},),
					getCol({
						text: HDSM.i18n.text.JVZ_EINSTUFUNG_LW,
						flex: 1.3,
						metadata: metaData.jvzEinstufungLw,
					},),
					getCol({
						text: HDSM.i18n.text.JVZ_EINSTUFUNG_VFW1,
						flex: 1.4,
						metadata: metaData.jvzEinstufungVfw,
					},),
					getCol({
						text: HDSM.i18n.text.JVZ_EINSTUFUNG_VFW,
						flex: 1.3,
						metadata: metaData.jvzEinstufungVb,
					},),
					getCol({
						text: HDSM.i18n.text.admin.benutzer.title.ERFASST_DURCH,
						flex: 1,
						metadata: metaData.erfasstDurch,
					},),
					getCol({
						text: HDSM.i18n.text.admin.benutzer.title.ERFASST_AM,
						flex: 0.8,
						metadata: metaData.erfasstAm,
					},),
					getCol({
						text: HDSM.i18n.text.admin.benutzer.title.BEGRUENDUNG,
						flex: 3,
						cellTooltip: true,
						metadata: metaData.begrundung,
					},)

				]
			}
		}
});
