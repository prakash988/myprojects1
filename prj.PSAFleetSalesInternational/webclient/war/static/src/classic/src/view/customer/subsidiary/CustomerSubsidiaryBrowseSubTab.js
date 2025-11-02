/**
 * Customer Subsidiary Browse SubTab
 *
 * @author petr.darbujan
 * @since 09.02.2022
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerSubsidiaryBrowseSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.BrowseGridPanel',
		'BC.i18n',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel',
		'PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryBrowseViewOTOModel',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTabController',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTabViewModel'
	],


	viewModel: { type: 'psafsCustomerSubsidiaryBrowseSubTabViewModel' },
	controller: /*  */ 'psafsCustomerSubsidiaryBrowseSubTabController',

	title: PSAFS.i18n.text.customer.subsidiary.title.SUBSIDIARIES,
	bind: {
		title: '{dialogTitle}'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			title: '',
			height: 200,
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTab.button.NEW_SUBSIDIARY,
						handler: 'onNewSubsidiary',
						bind: {
							permissionLevel: '{createPermissionLevel}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onSubsidiaryDetail',
						highlight: true,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					PSAFS.component.Button.createButton({
						iconCls: 'bc-button-excel-icon',
						text: BC.i18n.text.common.grid.menu.item.exportLabel.TEXT,
						handler: 'onExportButton',
						bind: {
							permissionLevel: '{exportPermissionLevel}'
						}
					}),
					PSAFS.component.Button.createButton({
						iconCls: 'bc-button-import-icon',
						text: 'Import',
						handler: 'onImportButton',
						bind: {
							permissionLevel: '{importPermissionLevel}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			gridConfig: PSAFS.EnumMetadata.grid.CustomerSubsidiaryGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			listeners: {
				itemdblclick: 'onItemdblclick'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryBrowseViewOTOModel.metadata.customerSubsidiaryListExportPermissionLevel.name
			},
			columns: function () {
				const m = PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMER_CODE,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE,
						metadata: m.customerCode,
						cellTooltip: true,
						renderer: 'customerCodeRenderer'
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_CODE1,
						metadata: m.customerNationalIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
						tooltip: PSAFS.i18n.text.customer.field.tooltip.CUSTOMER_LEGAL_NAME,
						metadata: m.customerLegalName,
						cellTooltip: true
					}),

					getCol({
						text: PSAFS.i18n.text.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTab.column.customerRrdiNumbers.LABEL,
						tooltip: PSAFS.i18n.text.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTab.column.customerRrdiNumbers.TOOLTIP,
						metadata: m.customerRrdiNumbers,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customerSubsidiarySubTab.grid.label.VALIDSINCE,
						metadata: m.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customerSubsidiarySubTab.grid.label.VALIDUNTIL,
						metadata: m.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CITY,
						metadata: m.city,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: m.zip,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customerSubsidiarySubTab.grid.label.STATE,
						metadata: m.state
					})
				];
			}
		}
	]
});