/**
 * RefusedPrizeList Widget
 *
 * @author User
 * @since 10-05-2019
 */

Ext.define('SDSC.community.widgets.prize.RefusedPrizeListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscRefusedPrizeListWidget',

	requires: [
		'BC.field.KeyValueCombo',
		'BC.grid.Grid',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.prize.RefusedPrizeItemOTOModel'
	],

	controller: 'sdscRefusedPrizeListWidgetController',
	viewModel: 'sdscRefusedPrizeListWidgetViewModel',
	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{newPrizeListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.prize.RefusedPrizeListWidget | Ext.Container} widget
			 * @param {Ext.Tool} tool
			 */
			handler: function (widget, tool) {
				if (!tool.toolMenu) {
					tool.toolMenu = widget.add({
						xtype: 'menu',
						items: [{
							text: SDSC.i18n.text.DATENEXPORT,
							cls: 'pop-up-menu-button',
							iconCls: 'x-far fa-file-excel',
							handler: function () {
								var grid = widget.down('bcGrid');
								grid.doExport();
							}
						}]
					});
				}
				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],

	title: SDSC.i18n.text.ABGELEHNTE_GEWINNE,
	layout: {
		type: 'vbox'
	},
	listeners: {
		refresh: 'onRefresh'
	},
	flex: { grow: 1 },
	items: [
		{
			xtype: 'component',
			html: SDSC.i18n.text.competition.prize.refusedPrizeListWidget.INFO_TEXT1,
			padding: '5 20'
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'component',
			cls: 'default-margin-tlr',
			html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE
		},
		{
			xtype: 'bcKeyValueCombo',
			cls: 'default-margin-lrb',
			reference: 'filterYear',
			labelAlign: 'left',
			labelWidth: 50,
			forceSelection: true,
			addEmptyValue: true,
			value: '',
			listeners: {
				change: 'onExecuteFilter'
			},
			store: {
				type: 'bcYearStore',
				minYear: new Date(2017),
				maxYear: new Date().getFullYear() + 1
			},
			editable: false,
			width: 160,
			bind: {
				value: '{year}'
			}
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			ui: 'seasc-grid',
			cls: 'competition-ranking-grid',
			selectable: {
				rows: false
			},
			columnMenu: null,
			bind: {
				store: '{refusedPrizeListStore}',
				selection: '{selectedRecord}'
			},
			columns: function () {
				var metaData = SDSC.modelGen.prize.RefusedPrizeItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.JAHR,
						tooltip: SDSC.i18n.text.JAHR,
						dataIndex: metaData.prizeAvailableYear.name,
						width: 60
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEW_AM,
						tooltip: SDSC.i18n.text.GEWONNEN_AM,
						dataIndex: metaData.wonAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 110
					},
					{
						text: SDSC.i18n.text.BEZEICHNUNG,
						tooltip: SDSC.i18n.text.GEWINNBEZEICHNUNG,
						dataIndex: metaData.prizeName.name,
						flex: { grow: 2 }
					},
					{
						text: SDSC.i18n.text.ANZAHL,
						tooltip: SDSC.i18n.text.ANZAHL_ABGELEHNT,
						dataIndex: metaData.count.name,
						align: 'right',
						width: 70
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.EINZ_WERT,
						tooltip: SDSC.i18n.text.EINZELWERT__BRUTTO_,
						dataIndex: metaData.totalPrice.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.GES_WERT,
						tooltip: SDSC.i18n.text.GESAMTWERT__BRUTTO_,
						dataIndex: metaData.price.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ABG_AM,
						tooltip: SDSC.i18n.text.ABGELEHNT_AM,
						dataIndex: metaData.refusedAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 110
					},
					{
						text: SDSC.i18n.text.ABG_VON,
						tooltip: SDSC.i18n.text.ABGELEHNT_DURCH,
						dataIndex: metaData.refusedByUserName.name,
						flex: { grow: 1 }
					}
				]
			}()
		}]
});
