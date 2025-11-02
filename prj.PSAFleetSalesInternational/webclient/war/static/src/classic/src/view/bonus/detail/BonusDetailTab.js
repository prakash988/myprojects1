/**
 * Bonus Detail Tab
 *
 * @author bretislav.kindl
 * @since 30.07.2021
 */
Ext.define('PSAFS.view.bonus.detail.BonusDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsBonusDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.plugin.MarketMandantLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusDetailOTOModel',
		'PSAFS.view.bonus.detail.BonusDetailTabController',
		'PSAFS.view.bonus.detail.BonusDetailTabViewModel',
		'PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTab',
		'PSAFS.view.bonus.detail.configuration.BonusConfigurationSubTab',
		'PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTab'
	],

	uses: [
		'PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab',
		'PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTab',
		'PSAFS.view.bonus.detail.payment.BonusPaymentSubTab',
		'PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTab'
	],

	controller: 'psafsBonusDetailTabController',
	viewModel: { type: 'psafsBonusDetailTabViewModel' },

	modeHolder: true,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRender'
	},

	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	scrollable: true,

	bbar: [
		'->',
		BC.component.Button.createButtonDelete({
			handler: 'onBonusDelete',
			highlight: true,
			hidden: true,
			bind: {
				permissionLevel: '{bonusRecord.bonusDeletionPermissionLevel}'
			}
		})
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'bonusRecord',
			bodyStyle: 'background-color: #f1f1f1;',
			scrollable: true,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},

			width: '100%',
			height: 130,

			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 220
			},
			plugins: [
				{
					ptype: 'psafsMarketMandantLogoPlugin',
					bindToRecordName: 'bonusRecord'
				}
			],
			items: [
				{
					minWidth: 250,
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 120,
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSCODE,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusCode,
							labelStyle: 'font-weight: bold;',
							tooltip: true,
							renderer: function (val) {
								return '<strong>' + val + '</strong>'
							}
						},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSNAME,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSSHORTNAME,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusShortName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSTYPE,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusType,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSRECIPIENTTYPE,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusRecipientType,
							tooltip: true
						},
					]
				},
				{
					minWidth: 250,
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 120,
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.VALIDITY_PERIOD,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.validSince,
							renderer: 'validityPeriodRenderer'
						},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSSTATE,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusState,
							tooltip: true
						},
						{},
						{},
						{
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.OWNERINFO,
							metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.ownerInfo,
							tooltip: true
						},
					]
				},
				{
					xtype: 'fieldset',
					reference: 'bonusCustomerInfoListFieldset',
					title: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.BONUSCUSTOMERINFOLIST,
					metadata: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusCustomerInfoList,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					scrollable: true,
					minWidth: 400,
					flex: 2,
					margin: '0 10 0 0'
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
			// setActiveTab: function (tab) {
			// 	this.callParent([arguments]);
			// 	if (tab.mode === 'edit') {
			// 		tab.fireEvent('aftersetmode', tab, tab.mode);
			// 	}
			// },
			listeners: {
				//tabchange: 'onSubTabChange'
				//reconfigure: 'onSubTabReconfigure'
			},
			tabItems: [
				{
					xtype: 'psafsBonusDetailBaseDataSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusBaseDataPermissionLevel.name,
					bonusModificationStep: null,
					listeners: {
						datachanged: 'onBonusBaseDataChanged',
						createNewBonusResult: 'onCreateNewBonusResult',
						beforerender: 'onBonusBaseDataBeforeRender'
					}
				},
				{
					xtype: 'psafsBonusCustomerRecipientSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusCustomerRecipientDataPermissionLevel.name,
					bonusModificationStep: PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_CUSTOMER_RECIPIENT_MODIFICATION.name,
					listeners: {
						//activate: 'onSlaveTabActivate',
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusConfigurationSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusConfigurationDataPermissionLevel.name,
					bonusModificationStep: PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_CONFIGURATION_MODIFICATION.name,
					listeners: {
						//activate: 'onSlaveTabActivate',
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusExclusionsSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusExclusionsDataPermissionLevel.name,
					bonusModificationStep: PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_EXCLUSIONS_MODIFICATION.name,
					listeners: {
						//activate: 'onSlaveTabActivate',
						datachanged: 'onSlaveTabDataChanged',
					}
				},
				{
					xtype: 'psafsBonusPaymentSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusPaymentDataPermissionLevel.name,
					bonusModificationStep: PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_PAYMENT_MODIFICATION.name,
					viewModel: {
						data: {
							customerId: null,
							protocolId: null,
						}
					},
					listeners: {
						//activate: 'onSlaveTabActivate',
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusPaymentBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusPaymentListPermissionLevel.name,
					bonusModificationStep: null,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				defaultActiveTab: '{defaultActiveTab}',
				tabPermissions: '{bonusRecord}'
			}
		}
	]
});