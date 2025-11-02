/**
 * CompetitionSaleRegistrationListWidget
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSaleRegistrationListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCompetitionSaleRegistrationListWidget',

	requires: [
		'BC.grid.Grid',
		'BC.utils.ComponentConstants',
		'EXT.i18n.Localizator',
		'Ext.grid.column.Date',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.competition.sales.CompetitionSaleRegistrationItemOTOModel'
	],

	viewModel: { type: 'sdscCompetitionSaleRegistrationListWidgetViewModel' },
	controller: 'sdscCompetitionSaleRegistrationListWidgetController',

	listeners: {
		refresh: 'onRefresh'
	},

	flex: { grow: 1 },

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{competitionSaleRegistrationListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.competition.CompetitionSaleRegistrationListWidget | Ext.Container} widget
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

	items: [
		{
			xtype: 'component',
			html: SDSC.i18n.text.VERKAUFE_AUS_INAKTIVEN_BENUTZERKONTEN_WERDEN_NICHT_ANGEZEIGT_,
			padding: '5 20',
			hidden: true,
			bind: {
				permissionLevel: '{uerAccountGroupExistenceNotificationViewingPermissionLevel}'
			},
		},
		{
			xtype: 'component',
			cls: 'section-separator',
			hidden: true,
			bind: {
				permissionLevel: '{uerAccountGroupExistenceNotificationViewingPermissionLevel}'
			},
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			style: 'overflow-y: hidden;',
			ui: 'seasc-grid',
			cls: 'competition-ranking-grid sales-registration-grid',

			listeners: {
				refresh: 'refreshRows',
				columnsort: 'refreshRows',
				updatedata: 'refreshRows'
			},

			selectable: {
				rows: false
			},

			itemConfig: {
				listeners: {
					painted: function (row) {
						var record = row.getRecord();
						var isSelected = record.get('isSelected');

						if (isSelected) {
							row.setCls('selected-rank')
						}
					},
					updatedata: function (row) {
						var record = row.getRecord();
						var isSelected = record.get('isSelected');

						if (isSelected) {
							row.setCls('selected-rank')
						}
					},
					positionedchange: function (row) {
						var record = row.getRecord();
						var isSelected = record.get('isSelected');

						if (isSelected) {
							row.setCls('selected-rank')
						}
					}
				}
			},

			flex: { grow: 1 },
			columnMenu: null,
			bind: {
				store: '{saleRegistrationListStore}',
				requestConfig: '{requestConfig}'
			},
			columns: function () {
				var metaData = SDSC.modelGen.competition.sales.CompetitionSaleRegistrationItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.N_G,
						dataIndex: metaData.carType.name,
						width: 50,
						renderer: 'keyValueRenderer'
					},
					{
						text: SDSC.i18n.text.KOM__NR_,
						dataIndex: metaData.commissionNumber.name,
						width: 80
					},
					{
						text: SDSC.i18n.text.KOM__JHR_,
						dataIndex: metaData.commissionYear.name,
						width: 60
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEMELDET,
						dataIndex: metaData.registrationDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.KUNDE,
						dataIndex: metaData.customerName.name,
						flex: { grow: 1 }
					},
					{
						text: SDSC.i18n.text.KUNDENK,
						dataIndex: metaData.customerCategory.name,
						width: 100
					},
					{
						text: SDSC.i18n.text.FGN,
						dataIndex: metaData.vin.name,
						flex: { grow: 1 }
					},
					{
						text: SDSC.i18n.text.MODELL,
						dataIndex: metaData.carModelCode.name,
						width: 80
					},
					{
						text: SDSC.i18n.text.community.widgets.competition.CompetitionSaleRegistrationListWidget.column.CARBRAND,
						dataIndex: metaData.carBrand.name,
						width: 80,
						renderer: 'keyValueRenderer'
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.AUFTRAGSD,
						dataIndex: metaData.sellingDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.AK_DATUM_,
						dataIndex: metaData.saleReportingDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 100
					},
					{
						text: SDSC.i18n.text.UPE,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						align: 'right',
						width: 130
					},
					{
						text: SDSC.i18n.text.PUNKTE,
						dataIndex: metaData.points.name,
						align: 'right',
						width: 70
					},
					{
						text: SDSC.i18n.text.COINS,
						dataIndex: metaData.coins.name,
						align: 'right',
						width: 70
					},
					{
						width: 50,
						align: 'right',
						hidden: true,
						bind: {
							hidden: '{isActionColumnHidden}'
						},
						cell: {
							tools: [
								{
									type: 'ellipsis-h',
									handler: 'onGridCellMenuTap'
								}
							]
						}
					}

				]
			}()
		}
	]
});
