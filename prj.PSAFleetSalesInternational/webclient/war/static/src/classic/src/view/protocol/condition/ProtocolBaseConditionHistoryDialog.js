/**
 * Protocol Base Condition History Dialog
 *
 * @author bretislav.kindl
 * @since 08.06.2021
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsProtocolBaseConditionHistoryDialog',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.ProtocolBaseConditionHistoryItemOTOModel'
	],

	title: PSAFS.i18n.text.admin.baseCondition.historyDialog.TITLE,

	width: 1200,
	maxHeight: 600,
	minHeight: 250,
	modal: true,

	autoWidth: true,
	resizable: true,

	validateOnShow: true,

	layout: 'fit',

	bbar: [
		'->',
		BC.component.Button.createButtonClose({
			handler: 'onBaseModelHistoryDialogClose'
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			sortableColumns: false,
			enableColumnMove: false,
			scrollable: true,
			height: '100%',
			border: true,
			bind: {
				store: '{baseConditionHistoryGridStore}',
				// selection: '{carModelHistoryGridSelectedRecord}'
			},

			columns: function () {
				const metaData = PSAFS.modelGen.protocol.promocode.ProtocolBaseConditionHistoryItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.NAME,
						metadata: metaData.protocolBaseConditionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.PROTOCOL_LEVEL,
						tooltip: PSAFS.i18n.text.PROTOCOL_LEVEL,
						metadata: metaData.protocolLevel,
						cellTooltip: true,
						width: 130
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DOCUMENT,
						metadata: metaData.documentName,
						renderer: 'documentColumnRenderer',
						cellTooltip: true,
						width: 200
					}),
					getCol({
						text: PSAFS.i18n.text.SALES_TYPE1,
						tooltip: PSAFS.i18n.text.SALES_TYPE1,
						metadata: metaData.salesType,
						cellTooltip: true,
						width: 130
					}),
					getCol({
						text: PSAFS.i18n.text.VALID_FROM,
						tooltip: PSAFS.i18n.text.VALID_FROM,
						metadata: metaData.validSince,
						cellTooltip: true,
						width: 100
					}),
					getCol({
						text: PSAFS.i18n.text.VALID_TILL,
						tooltip: PSAFS.i18n.text.VALID_TILL,
						metadata: metaData.validUntil,
						cellTooltip: true,
						width: 100
					}),
					getCol({
						text: PSAFS.i18n.text.PROTOCOL_TYPE,
						tooltip: PSAFS.i18n.text.PROTOCOL_TYPE,
						metadata: metaData.protocolTypeName,
						cellTooltip: true,
						width: 200
					}),
					getCol({
						text: PSAFS.i18n.text.MODELSET_DESCRIPTION,
						tooltip: PSAFS.i18n.text.MODELSET_DESCRIPTION,
						metadata: metaData.carModelSetName,
						cellTooltip: true,
						width: 200
					}),
					getCol({
						text: PSAFS.i18n.text.STANDARD_PROMO_CODES,
						tooltip: PSAFS.i18n.text.STANDARD_PROMO_CODES,
						metadata: metaData.defaultPromoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.AVAILABLE_PROMO_CODES,
						tooltip: PSAFS.i18n.text.AVAILABLE_PROMO_CODES,
						metadata: metaData.availablePromoCodes,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.baseCondition.historyDialog.column.state.LABEL,
						tooltip: PSAFS.i18n.text.admin.baseCondition.historyDialog.column.state.TOOLTIP,
						metadata: metaData.state,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.LAST_CHANGE_DATE,
						tooltip: PSAFS.i18n.text.LAST_CHANGE_DATE,
						metadata: metaData.changedAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.LAST_CHANGE_USER,
						tooltip: PSAFS.i18n.text.LAST_CHANGE_USER,
						metadata: metaData.changedByUserName,
						cellTooltip: true,
						width: 200
					})
				]
			}
		}
	]
});