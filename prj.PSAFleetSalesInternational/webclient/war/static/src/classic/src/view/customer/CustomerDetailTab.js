/**
 * CustomerDetails Tab
 *
 * @author Sreeraj Rajappan
 * @since 11-07-2017
 */
Ext.define('PSAFS.view.customer.CustomerDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.customer.RemainingValidityCounter',
		'PSAFS.component.externalSystem.ExternalSystemDataExportStatisticsContainer',
		'PSAFS.component.plugin.MarketLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.view.customer.CustomerDetailTabController',
		'PSAFS.view.customer.CustomerDetailTabViewModel',
		'PSAFS.view.customer.bonus.BonusBrowseSubTab'
	],

	uses: [
		'PSAFS.view.customer.address.CustomerAddressSubTab',
		'PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTab',
		'PSAFS.view.customer.care.CustomerCareSubTab',
		'PSAFS.view.customer.contact.CustomerContactBrowseSubTab',
		'PSAFS.view.customer.document.CustomerDocumentBrowseSubTab',
		'PSAFS.view.customer.interest.CustomerInterestSubTab',
		'PSAFS.view.customer.person.CustomerContactPersonBrowseSubTab',
		'PSAFS.view.customer.profile.CustomerProfileSubTab',
		'PSAFS.view.customer.protocol.ProtocolBrowseSubTab',
		'PSAFS.view.customer.protocol.RequestForDiscountSubTab',
		'PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTab',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTab',

		'PSAFS.view.customer.paymentTermList.CustomerPaymentTermListSubTab'
	],

	viewModel: { type: 'psafsCustomerDetailTabViewModel' },
	controller: 'psafsCustomerDetailTabController',

	getCustomerDetailsTabConfig: function () {
		return {
			xtype: 'psafsCustomerDetailTab'
		};
	},

	bind: {
		title: PSAFS.i18n.text.customer.title.CUSTOMER + '-' + '{customerDetailTitle}'
	},

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonPdf({
			handler: 'onGenerateLeaserReport',
			text: PSAFS.i18n.text.customer.CustomerDetailTab.button.text.GENERATELEASERPDF,
			hidden: true,
			bind: {
				behavior: '{customerReportBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonPdf({
			handler: 'onGenerateReport',
			text: PSAFS.i18n.text.customer.CustomerDetailTab.button.text.GENERATECLIENTPDF,
			hidden: true,
			bind: {
				behavior: '{customerReportBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			behavior: BC.utils.BehaviorUtils.behaviors.DISABLED.name,
			bind: {
				behavior: '{customerDeletionBtnBehavior}'
			}
		})
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			plugins: [
				{
					ptype: 'psafsMarketLogoPlugin',
					bindToRecordName: 'customerDetailData'
				}
			],
			autoScroll: true,
			width: 1050,
			height: 170,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 350,
				defaults: {
					width: 350,
					labelWidth: 130,
					labelStyle: 'line-height: 14px;',
					height: 18
				}

			},
			items: [
				{
					flex: 1,
					margin: '0 10 0 0',
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerCode.name + '}',
							renderer: function (val) {
								return '<strong>' + val + '</strong>'
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerNationalIdent.name + '}',
							renderer: function (val) {
								return '<strong>' + val + '</strong>'
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.view.customer.CustomerDetailTab.field.CUSTOMERVATIDENT,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerVatIdent.name + '}',
							renderer: function (val) {
								return '<strong>' + val + '</strong>'
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_LEGAL_NAME,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerLegalName.name + '}',
							tooltip: true
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.streetAndNumber.name + '}',
							tooltip: true
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.zipAndCity.name + '}',
							tooltip: true
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
							hidden: true,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.phone.name + '}',
								hidden: '{isCustomerPhoneHidden}'
							}
						}
					]
				},
				{
					defaults: {
						labelWidth: 150,
						height: 18
					},
					flex: 1,
					margin: '0 10 0 0',
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERBUSINESSTYPE,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerBusinessTypeName.name + '}',
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerType.name + '}',
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'psafsRemainingValidityCounter',
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerProtocolStatistics.name + '}',
								hidden: '{isRemainingValidityCounterHidden}'
							},
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.MAINCUSTOMERPERSONNAME,
							hidden: true,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.mainCustomerPersonName.name + '}',
								hidden: '{isCustomerMainPersonHidden}'
							},
							tooltip: true
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.COMPANY_HIERARCHY,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerRelationType.name + '}',
							renderer: 'customerRelationTypeRenderer'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERORIGIN,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOrigin.name + '}',
							renderer: 'keyValueRenderer',
							tooltip: true
						},
					]
				},
				{
					defaults: {
						labelWidth: 170,
						height: 18
					},
					flex: 1,
					margin: '0 10 0 0',
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.OWNERINFO,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.ownerInfo.name + '}',
							},
							tooltip: true
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.OWNER_PORTFOLIO,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.ownerAreaInfo.name + '}',
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_MANAGEMENT_LEVEL,
							behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerCareType.name + '}',
								behavior: '{customerCareTypeBehavior}'
							},
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.PRIORITY,
							behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerClassification.name + '}',
								behavior: '{customerCareTypeBehavior}'
							},
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'psafsExternalSystemDataExportStatisticsContainer',
							fieldLabel: PSAFS.i18n.text.customer.field.label.EXTERNAL_SYSTEM_DATA_EXPORT,
							labelAlign: 'left',
							bind: {
								externalSystemDataExportStatistics: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.externalSystemDataExportStatistics.name+ '}'
							},
							listeners: {
								exportdata: 'externalSystemDataExport'
							},
							height: 30
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			reference: 'customerDetailSlaveTabPanel',
			flex: 1,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			tabItems: [
				{
					xtype: 'psafsProtocolBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProtocolListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerPaymentTermListSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerPaymentTermListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerContactBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContactListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerContactPersonBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerPersonListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerAddressSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerAddressDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerProfileSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProfileDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerCareSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerCareDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerInterestSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerInterestDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerDocumentBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerDocumentListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerSubsidiaryBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerSubsidiaryListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerRrdiNumberSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerRrdiNumberRelationListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsRequestForDiscountSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProtocolRequestListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerBonusListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsBonusPaymentBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerBonusPaymentListPermissionLevel.name,
					viewModel: {
						data: {
							protocolId: null,
							bonusId: null
						}
					},
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{customerDetailData}',
				defaultActiveTabPermissionName: '{defaultActiveTab}'
			}
		}
	]
});