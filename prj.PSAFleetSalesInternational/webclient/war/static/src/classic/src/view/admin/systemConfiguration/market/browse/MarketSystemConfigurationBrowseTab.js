/**
 * Market System Configuration Browse Tab
 *
 * @author mariia.myhulia
 * @since 11.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsMarketSystemConfigurationBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationItemOTOModel',
		'PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTabController',
		'PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTabViewModel',
	],


	viewModel: { type: 'psafsMarketSystemConfigurationBrowseTabViewModel' },
	controller: /*  */ 'psafsMarketSystemConfigurationBrowseTabController',

	title: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.MarketSystemConfigurationGridViewType.constants.DEFAULT.name,

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.system.MarketSystemConfigurationBrowseViewOTOModel.metadata.marketSystemConfigurationListExportPermissionLevel.name,
			},

			listeners: {
				itemdblclick: 'onItemdblclick',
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
				prependButtons: true,
			},

			columns: function () {
				const m = PSAFS.modelGen.admin.system.MarketSystemConfigurationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						metadata: m.marketName,
						filter: {
							xtype: 'bcMandantColumnFilter',
							store: {
								url: 'systemConfiguration/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.CURRENCYNAME,
						metadata: m.currencyName
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.PREFERREDLANGUAGENAME,
						metadata: m.preferredLanguageName
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.TIMEZONE,
						metadata: m.timeZone
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.DISTANCEUNITTYPE,
						metadata: m.distanceUnitType,
						filter: {
							xtype: 'bcLocalizedEnumCombo'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.C1STCUSTOMERMANAGEMENTSUPPORTED,
						metadata: m.c1stCustomerManagementSupported,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.PROTOCOLMANAGEMENTSUPPORTED,
						metadata: m.protocolManagementSupported,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.FINANCIALAPPROVALSUPPORTED,
						metadata: m.financialApprovalSupported,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.LOGINENABLED,
						metadata: m.loginEnabled,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),

				]

			}
		}
	]
});