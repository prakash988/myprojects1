/**
 * Correction Planning Parameter History Dialog
 *
 * @author jaroslav.rulisek
 * @since 29.07.2021
 */
Ext.define('SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpCorrectionPlanningParameterHistoryDialog',

	requires: [
		'BC.IconClassMap',
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterHistoryItemOTOModel'
	],

	margin: 0,
	padding: 0,

	width: 1200,
	closable: false,

	title: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.TITLE,

	listeners: {
		show: 'reloadCorrectionPlanningHistoryGrid'
	},

	buttons: [
		'->',
		BC.component.Button.createButtonClose({
			handler: 'onCloseHistoryDialog'
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			maxHeight: 500,
			scrollable: true,
			bind: {
				store: '{correctionPlanningHistoryGridStore}'
			},
			columns: function () {

				let getCol = BC.utils.ClassicGridUtils.getColumnByType,
					meta = SDBP.modelGen.admin.planning.CorrectionPlanningParameterHistoryItemOTOModel.metadata;

				return [
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.PARAMETERDISCRIMINATOR,
						tooltip: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.PARAMETERDISCRIMINATOR_TOOLTIP,
						metadata: meta.parameterDiscriminator,
						cellTooltip: true,
						width: 150
					}),
					getCol({
						text: SDBP.i18n.text.VIEW_ADMIN_PARAMETER_CORRECTION_DETAIL_CORRECTIONPLANNINGPARAMETERHISTORYDIALOG_GRID_COLUMN_DISCRIMINATORCODES_CODE,
						tooltip: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.DISCRIMINATORCODES_TOOLTIP,
						metadata: meta.discriminatorCodes,
						cellTooltip: true,
						flex: 1
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.PARAMETERTYPE,
						tooltip: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog_.grid.column.PARAMETERTYPE_TOOLTIP,
						metadata: meta.parameterType,
						cellTooltip: true,
						width: 110
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.CORRECTIONINDAYS,
						tooltip: SDBP.i18n.text.view.admin.parameter.correction.detail.CorrectionPlanningParameterHistoryDialog.grid.column.CORRECTIONINDAYS_TOOLTIP,
						metadata: meta.correctionInDays,
						cellTooltip: true,
						width: 50
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_VON,
						tooltip: SDBP.i18n.text.GULTIG_VON,
						metadata: meta.validSince,
						cellTooltip: true,
						width: 100
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_BIS,
						tooltip: SDBP.i18n.text.GULTIG_BIS,
						metadata: meta.validUntil,
						cellTooltip: true,
						width: 100
					}),
					getCol({
						text: SDBP.i18n.text.BEMERKUNG,
						tooltip: SDBP.i18n.text.BEMERKUNG,
						metadata: meta.description,
						cellTooltip: true,
						width: 150
					}),
					getCol({
						text: SDBP.i18n.text.AKTIV,
						metadata: meta.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true,
						width: 50
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_AM,
						metadata: meta.changedAt,
						width: 100
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_VON,
						metadata: meta.changedByUserName,
						width: 120
					}),
				];
			}
		}
	]
});