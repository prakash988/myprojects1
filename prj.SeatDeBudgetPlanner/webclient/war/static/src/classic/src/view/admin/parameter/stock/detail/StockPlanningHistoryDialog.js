/**
 * Stock History Dialog
 *
 * @author bretislav.kindl
 * @since 23.07.2021
 */
Ext.define('SDBP.view.admin.parameter.stock.detail.StockPlanningHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpStockHistoryDialog',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.StockPlanningParameterHistoryItemOTOModel'
	],


	minWidth: 1200,
	maxWidth: 2000,
	maxHeight: 700,
	modal: true,
	title: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.TITLE,
	validateOnShow: true,

	resizable: true,

	layout: 'fit',

	listeners: {
		resize: function (component, x, y) {
			const grid = component.down('bcGridPanel');
			grid.setSize(x - 5, '100%');
		},
		beforeShow: function (component) {
			const parent = component.up(),
				parentWidth = parent.getWidth() - 40;
			let width;
			if (component.getMaxWidth() < parentWidth) {
				width = component.getMaxWidth();
			} else if (component.getMinWidth() < parentWidth) {
				width = parentWidth;
			} else {
				width = component.getMinWidth();
			}
			component.setWidth(width);
		}
	},

	buttons: [
		'->',
		BC.component.Button.createButtonClose({
			handler: 'onStockHistoryDialogClose'
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			bind: {
				store: '{stockModelHistoryGridStore}'
			},
			scrollable: true,
			flex: 1,

			columns: function () {
				const m = SDBP.modelGen.admin.planning.StockPlanningParameterHistoryItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CUSTOMERCATEGORYCODES,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CUSTOMERCATEGORYCODES1,
						metadata: m.customerCategoryCodes,
						flex: 3,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CARMODELCODES,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CARMODELCODES1,
						metadata: m.carModelCodes,
						flex: 2,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.STOCKINDAYS,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.STOCKINDAYS1,
						metadata: m.stockInDays,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.VALIDSINCE,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.VALIDSINCE1,
						metadata: m.validSince,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.VALIDUNTIL1,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.VALIDUNTIL,
						metadata: m.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.ACTIVE1,
						metadata: m.active,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CHANGEDAT1,
						metadata: m.changedAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CHANGEDBYUSERNAME1,
						tooltip: SDBP.i18n.text.view.admin.parameter.stock.StockHistoryDialog.grid.column.CHANGEDBYUSERNAME,
						metadata: m.changedByUserName,
						cellTooltip: true
					})
				]
			}
		}
	]
});