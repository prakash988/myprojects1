/**
 * transport Planning Parameter History Dialog
 *
 * @author Vivek.gn
 * @since 23-06-2021
 */
Ext.define('SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpTransportPlanningParameterHistoryDialog',

	requires: [
		'BC.IconClassMap',
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterHistoryItemOTOModel'
	],

	margin: 0,
	padding: 0,

	width: 1250,
	height: 250,
	closable: false,

	title: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.TITLE,

	listeners: {
		show: 'reloadTransportPlanningHistoryGrid'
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
			height: 200,
			scrollable: true,
			bind: {
				store: '{transportPlanningHistoryGridStore}'
			},
			columns: function () {

				let getCol = BC.utils.ClassicGridUtils.getColumnByType,
					meta = SDBP.modelGen.admin.planning.TransportPlanningParameterHistoryItemOTOModel.metadata;

				return [
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.CARMODELCODES,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.CARMODELCODES_TOOLTIP,
						metadata: meta.carModelCodes,
						cellTooltip: true,
						width: 170
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSSHIPPOINTNAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSSHIPPOINTNAME_TOOLTIP,
						metadata: meta.transshipPointName,
						cellTooltip: true,
						width: 100
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSITINDAYS,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSITINDAYS_TOOLTIP,
						metadata: meta.transitInDays,
						cellTooltip: true,
						width: 110
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSSHIPINDAYS,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSSHIPINDAYS_TOOLTIP,
						metadata: meta.transshipInDays,
						cellTooltip: true,
						width: 150
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSITTODEALERINDAYS,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.TRANSITTODEALERINDAYS_TOOLTIP,
						metadata: meta.transitToDealerInDays,
						cellTooltip: true,
						width: 120
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.VALIDSINCE,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.VALIDSINCE_TOOLTIP,
						metadata: meta.validSince,
						cellTooltip: true,
						width: 130
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.VALIDUNTIL,
						tooltip: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.VALIDUNTIL_TOOLTIP,
						metadata: meta.validUntil,
						cellTooltip: true,
						width: 150
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.ACTIVE,
						metadata: meta.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true,
						width: 70
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.CHANGEDAT,
						metadata: meta.changedAt,
						width: 100
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.detail.TransportPlanningParameterHistoryDialog.grid.column.CHANGEDBYUSERNAME,
						metadata: meta.changedByUserName,
						width: 120
					}),
				];
			}
		}
	]
});