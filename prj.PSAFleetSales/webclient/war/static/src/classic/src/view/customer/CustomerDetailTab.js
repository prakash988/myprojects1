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
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.OtherMandantDataLinkButton',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.view.customer.CustomerDetailTabController',
		'PSAFS.view.customer.CustomerDetailTabViewModel',
		'PSAFS.view.customer.NewCustomerWizard',
		'PSAFS.view.customer.address.CustomerAddressSubTab',
		'PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTab',
		'PSAFS.view.customer.carbonus.CustomerCarBonusSubTab',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialog',
		'PSAFS.view.customer.care.CustomerCareSubTab',
		'PSAFS.view.customer.contact.CustomerContactBrowseSubTab',
		'PSAFS.view.customer.contract.CustomerContractSubTab',
		'PSAFS.view.customer.dealeraccess.DealerAccessSubTab',
		'PSAFS.view.customer.document.CustomerDocumentBrowseSubTab',
		'PSAFS.view.customer.interest.CustomerInterestSubTab',
		'PSAFS.view.customer.person.CustomerContactPersonBrowseSubTab',
		'PSAFS.view.customer.profile.CustomerProfileSubTab',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTab',
		'PSAFS.view.customer.user.CustomerUserManagementSubTab'
	],

	uses: [
		'PSAFS.view.customer.CustomerFindingDialog',
		'PSAFS.view.customer.NewCustomerWizard'
	],

	viewModel: { type: 'psafsCustomerDetailTabViewModel' },
	controller: 'psafsCustomerDetailTabController',

	getCustomerDetailsTabConfig: function () {
		return {
			xtype: 'psafsCustomerDetailTab'
		};
	},

	lazyItems: [
		{ xtype: 'psafsCustomerFindingDialog', lazyConfigName: 'customerFindingDialog' }
	],

	//carBonusDetailDialog --------------------------------------------------------------------------------------
	carBonusDetailDialogCfg: {
		xtype: 'psafsCustomerCarBonusApplicationDetailDialog',
		viewModel: {
			data: {
				carBonusApplicationId: null
			}
		}
	},

	/**
	 * @return {PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialog} dialog instance
	 */
	getCarBonusDialog: function () {
		if (!this.carBonusDetailDialog || (this.carBonusDetailDialog && this.carBonusDetailDialog.destroyed)) {
			this.carBonusDetailDialog = this.add(this.carBonusDetailDialogCfg);
		}

		return this.carBonusDetailDialog;
	},

	getNewCustomerWizardConfig: function () {
		return { xtype: 'psafsNewCustomerWizard' }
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
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			behavior: BC.utils.BehaviorUtils.behaviors.DISABLED.name,
			bind: {
				behavior: '{customerDeletionBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonNew({
			handler: 'onNewCarBonus',
			text: PSAFS.i18n.text.car.btn.label.CREATECARBONUSAPPLICATION,
			behavior: BC.utils.BehaviorUtils.behaviors.DISABLED.name,
			bind: {
				behavior: '{carBonusLinkBtnBehavior}'
			}
		}),
		{
			xtype: 'button',
			highlight: true,
			text: PSAFS.i18n.text.customer.button.label.LINKOTHERCUSTOMER,
			cls: 'linkOtherCustomerBtn',
			iconCls: 'fa fa-link',
			behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN.name,
			bind: {
				behavior: '{customerLinkBtnBehavior}'
			},
			handler: 'onClickBtnLinkOtherCustomer'
		},
		{
			xtype: 'button',
			highlight: true,
			text: PSAFS.i18n.text.customer.button.label.UNLINKOTHERCUSTOMER,
			cls: 'unlinkOtherCustomerBtn',
			iconCls: 'fa fa-chain-broken',
			behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN.name,
			bind: {
				behavior: '{customerUnlinkBtnBehavior}'
			},
			handler: 'onClickBtnUnlinkOtherCustomer'
		}
	],

	items: [
		{
			xtype: 'psafsHeaderContainer',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			autoScroll: true,
			width: 1050,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 350,
				defaults: {
					width: 350,
					labelWidth: 120,
					labelStyle: 'line-height: 14px;',
					height: 10
				},
				flex: 1
			},
			items: [
				{
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.BUSINESSCUSTOMERNUMBER_CUSTOMERNATIONALIDENT,
							bind: {
								value: '{customerNumberAndNationalIdent}'
							},
							renderer: function (val) {
								return (val) ? '<strong>' + val + '</strong>' : '';
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerName.name + '}'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.streetAndNumber.name + '}'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.zipAndCity.name + '}'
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
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERORIGIN,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOrigin.name + '}',
							renderer: 'keyValueRenderer',
							labelWidth: 130
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerType.name + '}',
							renderer: 'keyValueRenderer',
							labelWidth: 130
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.MAINCUSTOMERPERSONNAME,
							hidden: true,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.mainCustomerPersonName.name + '}',
								hidden: '{isCustomerMainPersonHidden}'
							},
							labelWidth: 130
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERRELATIONTYPE,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerRelationType.name + '}',
							renderer: 'keyValueRenderer',
							labelWidth: 130
						},

						{
							xtype: 'fieldcontainer',
							fieldLabel: PSAFS.i18n.text.customer.field.label.PSA_CUSTOMERS,
							hidden: true,
							height: 24,
							bind: {
								hidden: '{isLinkedMandantCustomerHidden}'
							},
							labelWidth: 130,
							defaults: {
								xtype: 'psafsOtherMandantDataLinkButton',
								linkTarget: 'CUSTOMER',
								hidden: true
							},
							items: [
								{
									formLine: true,
									bind: {
										otherMandantDataLink: '{linkedMandantCustomer0}'
									},
									margin: '0 5 0 0'
								},
								{
									formLine: true,
									bind: {
										otherMandantDataLink: '{linkedMandantCustomer1}'
									}
								}
							]
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					defaults: {
						labelWidth: 141,
						height: 10
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.dealerNameAndNumber.name + '}'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.SALESMAN,
							bind: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.responsibleDealerPerson.name + '}',
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'bcDisplayField',
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.salesAreaNameAndResponsibleUsers.name + '}',
								fieldLabel: '{responsibleSalesAreaUserLabel}'
							}
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERCARETYPE,
							behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerCareType.name + '}',
								behavior: '{customerCareTypeBehavior}'
							},
							renderer: 'keyValueRenderer'
						},
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CLASSIFICATION,
							behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
							bind: {
								value: '{customerDetailData.' + PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerClassification.name + '}',
								behavior: '{customerCareTypeBehavior}'
							},
							renderer: 'keyValueRenderer'
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			modalTabModification: true,
			reference: 'slaveTabPanel',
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
					xtype: 'psafsCustomerContractSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						carbonuslist: 'onCarBonusList'
					}
				},
				{
					xtype: 'psafsCustomerUserManagementSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerUserManagementDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerCarBonusSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged',
						beforerender: 'onCustomerCarBonusSubTabBeforeRender'
					}
				},
				{
					xtype: 'psafsApplicationAdvertisingSubsidySubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel.name,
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
					xtype: 'psafsDealerAccessSubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerDealerAccessDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsCustomerSubsidiarySubTab',
					tabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerSubsidiaryDataPermissionLevel.name,
					listeners: {
						datachanged: 'onSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{customerDetailData}',
				defaultActiveTabPermissionName: '{defaultActiveTabPermissionName}'
			}
		}
	]
});
