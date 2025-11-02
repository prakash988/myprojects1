/**
 * Central Account List BrowseTab
 *
 * @author ilja.meleskevic
 * @since 10/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCentralAccountListBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountBrowseViewOTOModel',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountItemOTOModel',
		'PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTabController',
		'PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTabViewModel'
	],

	viewModel: { type: 'psafsCentralAccountListBrowseTabViewModel' },
	controller: /*  */ 'psafsCentralAccountListBrowseTabController',

	title: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CENTRALACCOUNTLISTBROWSETAB,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.CentralAccountGridViewType.constants.DEFAULT.name,

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.centralaccount.CentralAccountBrowseViewOTOModel.metadata.centralAccountExportListPermissionLevel.name
			},

			listeners: {
				itemdblclick: 'onDetailClick'
			},

			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonDetail({
						handler: 'onDetailClick',
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true
			},
			plugins: [
				{
					ptype: 'psafsGridToolboxPlugin',
					tools: [
						{
							xtype: 'tbseparator',
						},
						PSAFS.component.Button.createButtonNew({
							text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.button.ADDCENTRALACCOUNT,
							listeners: {
								click: 'onAddCentralAccount'
							},
							bind: {
								permissionLevel: '{centralAccountCreationPermissionLevel}'
							},
							highlight: true
						})
					]
				}
			],
			columns: function () {
				const m = PSAFS.modelGen.admin.centralaccount.CentralAccountItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					PSAFS.component.grid.ColumnFactory.marketFilterColumn(
						m.marketName,
						'centralAccount/readAvailableFilterMarketNameList.json'
					),
					PSAFS.component.grid.ColumnFactory.brandFilterColumn(
						m.mandant,
						'centralAccount/readAvailableFilterMandantList.json'
					),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.rrdiNumber.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.rrdiNumber.TOOLTIP,
						metadata: m.rrdiNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.webdacNumber.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.webdacNumber.TOOLTIP,
						metadata: m.webdacNumber,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.accountName.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.accountName.TOOLTIP,
						metadata: m.accountName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.actorType.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.actorType.TOOLTIP,
						metadata: m.actorType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.zip.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.zip.TOOLTIP,
						metadata: m.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.city.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.city.TOOLTIP,
						metadata: m.city,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.availableSalesType.TEXT,
						tooltip: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab.grid.column.availableSalesType.TOOLTIP,
						metadata: m.protocolSalesTypes,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							store: {
								type: 'bcKeyValueStore',
								url: 'centralAccount/readAvailableFilterProtocolSaleTypeList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					})
				];
			}
		}
	]
});