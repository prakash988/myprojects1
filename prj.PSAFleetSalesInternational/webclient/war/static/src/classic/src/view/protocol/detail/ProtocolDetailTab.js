/**
 * Protocol Detail Sub Tab
 *
 * @author priyanka.khatawate
 * @since 30-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.ProtocolDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.view.tab.SlaveTabPanel',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.externalSystem.ExternalSystemDataExportStatisticsContainer',
		'PSAFS.component.field.Confidential',
		'PSAFS.component.plugin.MarketMandantLogoPlugin',
		'PSAFS.component.plugin.OriginTypeLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.ProtocolDetailOTOModel',
		'PSAFS.view.protocol.detail.ProtocolDetailTabController',
		'PSAFS.view.protocol.detail.ProtocolDetailTabViewModel'
	],

	uses: [
		'PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab',
		'PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTab',
		'PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTab',
		'PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTab',
		'PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTab',
		'PSAFS.view.protocol.detail.request.ProtocolRequestSubTab'   // ProtocolRequestSubTab-s are added dynamically if exists
	],

	controller: /* */  'psafsProtocolDetailTabController',
	viewModel: { type: 'psafsProtocolDetailTabViewModel' },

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

		BC.component.Button.createButtonDetail({
			handler: 'onProtocolHistory',
			iconCls: 'fa fa-history',
			hidden: true,
			text: PSAFS.i18n.text.protocol.protocolDetail.button.text.HISTORY,
			bind: {
				permissionLevel: '{protocolRecord.viewProtocolProtocolHistoryListPermissionLevel}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onProtocolDelete',
			highlight: true,
			hidden: true,
			bind: {
				permissionLevel: '{protocolRecord.protocolDeletionPermissionLevel}'
			}
		})
	],
	items: [
		{
			xtype: 'psafsHeaderContainer',
			bindToRecord: 'protocolRecord',
			bodyStyle: 'background-color: #f1f1f1;',
			scrollable: true,
			plugins: [
				{
					ptype: 'psafsMarketMandantLogoPlugin',
					bindToRecordName: 'protocolRecord'
				},
				{
					ptype: 'psafsOriginTypeLogoPlugin',
					bindToRecordName: 'protocolRecord'
				}
			],
			layout: {
				type: 'hbox',
				align: 'stretch'
			},

			width: '100%',
			height: 150,

			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 220
			},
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
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_CODE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerCode,
							fieldStyle: 'font-weight: bold;',
							labelStyle: 'font-weight: bold;'
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerNationalIdent,
							fieldStyle: 'font-weight: bold;',
							labelStyle: 'font-weight: bold;'
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerLegalName,
							renderer: 'customerLegalNameRenderer',
							fieldStyle: 'font-weight: bold;',
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.STREET_NO,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.streetAndNumber,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.ZIP_CITY,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.zipAndCity,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.TELEPHONE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.phone,
							permissionLevel: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.phoneFieldPermissionLevel.name,
							tooltip: true
						}
					]
				},
				{
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 150,
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.ADRESS_TYPE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerType,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.MAIN_CONTACT_PERSON,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.mainCustomerPersonName,
							permissionLevel: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.mainCustomerPersonNameFieldPermissionLevel.name,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.COMPANY,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerRelationType,
							tooltip: true
						},
						{
							xtype: 'psafsExternalSystemDataExportStatisticsContainer',
							fieldLabel: PSAFS.i18n.text.protocol.field.label.EXTERNAL_SYSTEM_DATA_EXPORT,
							labelAlign: 'left',
							bind: {
								externalSystemDataExportStatistics: '{protocolRecord.' + PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.externalSystemDataExportStatistics.name + '}'
							},
							listeners: {
								exportdata: 'externalSystemDataExport'
							},
							height: 30
						},
						{
							xtype: 'psafsConfidentialField',
							bind: {
								hidden: '{!protocolRecord.confidential}'
							}
						},

					]
				},
				{
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 140,
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.ID_PROTOCOL,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolCode,
							tooltip: true,
						},
						{
							fieldLabel: PSAFS.i18n.text.PROTOCOL_TYPE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolTypeName,
							tooltip: true,
						},
						{
							fieldLabel: PSAFS.i18n.text.PROMO_CODE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.promoCodes
						},
						{
							fieldLabel: PSAFS.i18n.text.SALES_TYPE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.salesType
						},
						{
							fieldLabel: PSAFS.i18n.text.PROTOCOL_LEVEL,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolLevel
						}
					]
				}, {
					flex: 1,
					margin: '0 10 0 0',
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 150,
						height: 18
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.OWNER,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.ownerInfo,
							tooltip: true,
						},
						{
							fieldLabel: PSAFS.i18n.text.STATUS_RESPONSIBLE,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.protocolState,
							fieldStyle: 'font-weight: bold;',
							tooltip: true,
							height: 24,
							padding: '0 0 12 0',
							bind: {
								hidden: '{protocolStateModificationVisibility}'
							}
						},
						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.STATUS_RESPONSIBLE,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							height: 28,
							padding: '0 0 8 0',
							bind: {
								hidden: '{!protocolStateModificationVisibility}'
							},
							hidden: true,
							items: [
								{
									xtype: 'button',
									cls: 'protocolRequestStateOrangeCls',
									bind: {
										text: '{protocolStateButtonText}',
										tooltip: '{protocolStateButtonText}'
									},
									handler: 'protocolStateButtonClick'
								}
							]
						},
						{
							fieldLabel: PSAFS.i18n.text.PROTOCOL_CARE_BY,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerCareType
						},
						{
							fieldLabel: PSAFS.i18n.text.CLASIFICATION,
							metadata: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.customerClassificationName
						}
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
			listeners: {
				reconfigure: 'onSubTabReconfigure'
			},
			tabItems: [
				{
					xtype: 'psafsProtocolDetailBaseDataSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolBaseDataPermissionLevel.name,
					listeners: {
						beforerender: 'onProtocolBaseDataBeforeRender',
						datachanged: 'onProtocolBaseDataChanged',
						opendiscountdata: 'onProtocolRequestSubTabDataChanged',
						newprotocolrequest: 'onNewProtocolRequest'
					}
				},
				{
					xtype: 'psafsProtocolDiscountSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolDiscountDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						newprotocolrequest: 'onNewProtocolRequest'
					}
				},
				{
					xtype: 'psafsProtocolDealerAccessDataSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolDealerAccessDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsProtocolLeaserSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolLeaserDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusPaymentBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.protocol.ProtocolDetailOTOModel.metadata.viewProtocolBonusPaymentListPermissionLevel.name,
					viewModel: {
						data: {
							customerId: null,
							bonusId: null
						}
					},
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				defaultActiveTab: '{defaultActiveTab}',
				tabPermissions: '{protocolRecord}'
			}
		}
	]

});