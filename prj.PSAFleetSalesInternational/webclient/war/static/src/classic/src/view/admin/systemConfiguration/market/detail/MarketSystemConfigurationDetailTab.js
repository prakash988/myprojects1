/**
 * Market System Configuration Detail
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsMarketSystemConfigurationDetailTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.view.panel.SlaveTab',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.grid.systemConfiguration.marketMandant.MarketMandantSystemConfigurationGrid',
		'PSAFS.component.plugin.MarketLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel',
		'PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTabController',
		'PSAFS.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTabViewModel',
		'PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab'
	],

	uses: [
		'PSAFS.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid'
	],


	viewModel: {
		type: 'psafsMarketSystemConfigurationDetailTabViewModel'
	},

	controller: 'psafsMarketSystemConfigurationDetailTabController',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	listeners: {
		render: 'onRefresh',

	},

	title: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetailTab.TITLE,

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'marketDetail',
			scrollable: true,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			plugins: [
				{
					ptype: 'psafsMarketLogoPlugin',
					bindToRecordName: 'marketDetail'
				},
			],
			height: 130,

			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
			},

			items: [
				{
					flex: 1,
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 200,
						labelStyle: 'line-height: 14px;',
						height: 20
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.NAME,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.market,
							permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.marketFieldPermissionLevel,
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.field.label.CURRENCY,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.currencyName,
						},
						{
							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.PREFERREDLANGUAGENAME,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.preferredLanguageName,
						},
						// {
						// 	fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.TIMEZONE,
						// 	metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.timeZone,
						// },
						{
							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab.grid.column.DISTANCEUNITTYPE,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.distanceUnitType,
						},

					]
				},
				{
					flex: 3,
					defaults: {
						xtype: 'bcCheckBox',
						labelWidth: 250,
						labelStyle: 'line-height: 14px;',
						height: 20,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
					},
					items: [
						{

							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.C1STCUSTOMERMANAGEMENTSUPPORTED,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.c1stCustomerManagementSupported,
						},
						{

							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.PROTOCOLMANAGEMENTSUPPORTED,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.protocolManagementSupported,
						},
						{

							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.FINANCIALAPPROVALSUPPORTED,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.financialApprovalSupported,
						},
						{

							fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.LOGINENABLED,
							metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.loginEnabled,
						},
					]
				}
			]
		},

		{

			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			flex: 1,
			height: 300,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],

			defaultActiveTabPermissionName: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.marketSystemConfigurationBaseDataViewingPermissionLevel.name,

			tabItems: [
				{
					xtype: 'psafsMarketSystemConfigurationDetailSubTab',
					tabPermissionName: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.marketSystemConfigurationBaseDataViewingPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},

				{
					xtype: 'bcSlaveTab',
					title: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.subtab.brandConfiguration.TITLE,
					tabPermissionName: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.marketMandantSystemConfigurationListViewingPermissionLevel.name,
					items: [{
						xtype: 'psafsMarketMandantSystemConfigurationGrid',
						listeners: {
							datachanged: 'onSlaveTabDataChanged'
						}
					}],

				},
				{
					xtype: 'bcSlaveTab',
					title: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.MarketSystemConfigurationDetail.subtab.externalSystemConfiguration.TITLE,
					tabPermissionName: PSAFS.modelGen.admin.system.MarketSystemConfigurationDetailOTOModel.metadata.externalSystemConfigurationListViewingPermissionLevel.name,
					items: [{
						xtype: 'psafsExternalSystemConfigurationGrid'
					}],

				},
			],

			bind: {
				defaultActiveTab: '{defaultActiveTab}',
				tabPermissions: '{marketDetail}'
			}

		}
	]
});