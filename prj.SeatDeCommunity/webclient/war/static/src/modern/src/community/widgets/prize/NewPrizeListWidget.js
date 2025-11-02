/**
 * NewPrizeList Widget
 *
 * @author vladislav.kostka
 * @since 13. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.NewPrizeListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscNewPrizeListWidget',

	requires: [
		'BC.field.KeyValueCombo',
		'BC.grid.Grid',
		'BC.store.YearStore',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Date',
		'Ext.grid.column.Number',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.prize.NewPrizeItemOTOModel'
	],

	controller: 'sdscNewPrizeListWidgetController',
	viewModel: 'sdscNewPrizeListWidgetViewModel',

	getPrizeAcceptanceDialog: function () {
		if (!this.prizeAcceptanceDialog || this.prizeAcceptanceDialog.isDestroyed) {
			this.prizeAcceptanceDialog = this.add({
				xtype: 'sdscPrizeAcceptanceDialog',
				listeners: {
					dataChanged: 'onPrizeAcceptanceSave'
				}
			});
		}
		return this.prizeAcceptanceDialog;
	},

	listeners: {
		refresh: 'onRefresh'
	},

	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{newPrizeListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.prize.NewPrizeListWidget | Ext.Container} widget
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

	title: SDSC.i18n.text.NEUE_GEWINNE,

	flex: { grow: 1 },

	items: [

		{
			xtype: 'component',
			html: SDSC.i18n.text.competition.prize.newPrizeListWidget.INFO_TEXT1,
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
			listeners: {
				change: 'onExecuteFilter'
			},
			cls: 'default-margin-lrb',
			labelAlign: 'left',
			labelWidth: 50,
			forceSelection: true,
			addEmptyValue: true,
			value: '',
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
			flex: 1,
			minHeight: 100,
			columnMenu: null,
			bind: {
				store: '{newPrizeListStore}',
				selection: '{selectedRecord}'
			},

			columns: function () {
				var metaData = SDSC.modelGen.prize.NewPrizeItemOTOModel.metadata;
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
						width: 100
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.DAT_GWZW,
						tooltip: SDSC.i18n.text.DATUM_GEWINNZUWEISUNG,
						dataIndex: metaData.prizeAvailableAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.BEZEICHNUNG,
						tooltip: SDSC.i18n.text.GEWINNBEZEICHNUNG,
						dataIndex: metaData.prizeName.name,
						flex: { grow: 2 }
					},
					{
						text: SDSC.i18n.text.ANZAHL,
						tooltip: SDSC.i18n.text.ANZAHL,
						dataIndex: metaData.count.name,
						align: 'right',
						width: 70
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.EINZ_WERT,
						tooltip: SDSC.i18n.text.EINZELWERT__BRUTTO_,
						dataIndex: metaData.price.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'numbercolumn',
						text: SDSC.i18n.text.GES_WERT,
						tooltip: SDSC.i18n.text.GESAMTWERT__BRUTTO_,
						dataIndex: metaData.totalPrice.name,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 140
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ABL_FRIST,
						tooltip: SDSC.i18n.text.ABLEHNUNGSFRIST,
						dataIndex: metaData.refusalDeadline.name,
						format: BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds,
						width: 140
					},
					{
						text: SDSC.i18n.text.BEARB_,
						tooltip: SDSC.i18n.text.GEWINN_BEARBEITEN,
						width: 120,
						align: 'center',
						cell: {
							tools: [{
								type: 'edit',
								handler: 'onEdit'
							}]
						},
						bind: {
							permissionLevel: '{prizeAcceptanceDecidingPermissionLevel}'
						}
					}
				]
			}()
		}
	]
});
