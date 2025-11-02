/**
 * Main NavigationBar
 *
 * @author bretislav.kindl
 * @since 06.08.2020
 */
Ext.define('PSAFS.component.main.MainNavigationBar', {
	extend: 'BC.component.toolbar.MenuToolbar',
	alias: 'widget.psafsMainNavigationBar',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.TaskUtils',
		'Ext.button.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserActionPermissionsOTOModel',
		'PSAFS.utils.RequestUtils',
		'PSAFS.view.admin.massOperation.MassOperationBrowseTab',
		'PSAFS.view.admin.massOperation.MassOperationBrowseTab',
		'PSAFS.view.admin.protocol.ProtocolMarkExportDialog',
		'PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab'
	],
	uses: [
		'BC.utils.BehaviorUtils',
		'BCQRZ.view.job.QuartzJobBrowseTab',
		'PSAFS.view.admin.AdminDetailTab',
		'PSAFS.view.admin.benefit.BenefitBrowseTab',
		'PSAFS.view.admin.capReferences.CapReferencesBrowseTab',
		'PSAFS.view.admin.carBrand.CarBrandBrowseTab',
		'PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTab',
		'PSAFS.view.admin.customer.ImportCustomerSubsidiariesDialog',
		'PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTab',
		'PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTab',
		'PSAFS.view.admin.exportC1sInitData.ExportC1stInitDataDialog',
		'PSAFS.view.admin.external.ExternalSystemLogBrowseTab',
		'PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTab',
		'PSAFS.view.admin.kamDistrict.KamDistrictBrowseTab',
		'PSAFS.view.admin.model.CarModelBrowseTab',
		'PSAFS.view.admin.model.CarModelSetBrowseTab',
		'PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab',
		'PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab',
		'PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTab',
		'PSAFS.view.admin.protocol.ExportProtocolCommercialPolicyDialog',
		'PSAFS.view.admin.protocol.ImportProtocolCommercialPolicyDialog',
		'PSAFS.view.admin.protocol.ProtocolOverlappingFixConfigurationDialog',
		'PSAFS.view.admin.system.ExternalSystemExportSchedulerDialog',
		'PSAFS.view.admin.systemConfiguration.external.ExternalSystemConfigurationBrowseTab',
		'PSAFS.view.admin.systemConfiguration.market.browse.MarketSystemConfigurationBrowseTab',
		'PSAFS.view.admin.systemConfiguration.marketMandant.browse.MarketMandantSystemConfigurationBrowseTab',
		'PSAFS.view.contact.ContactBrowseTab',
		'PSAFS.view.customer.CustomerBrowseTab',
		'PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTab',
		'PSAFS.view.customerUser.note.CustomerUserNotesTab',
		'PSAFS.view.dashboard.DashboardTab',
		'PSAFS.view.dealer.DealerBrowseTab',
		'PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTab',
		'PSAFS.view.main.MainTabPanel',
		'PSAFS.view.protocol.ProtocolBrowseTab',
		'PSAFS.view.protocol.accounting.ProtocolAccountingDefinitionBrowseTab',
		'PSAFS.view.protocol.authorization.AuthorizationBrowseTab',
		'PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTab',
		'PSAFS.view.protocol.promoCode.PromoCodeBrowseTab',
		'PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTab',
		'PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTab',
		'PSAFS.view.protocol.scoringKpi.browse.ScoringKpiValueBrowseTab',
		'PSAFS.view.protocol.subSubChannel.browse.SubSubChannelBrowseTab',
		'PSAFS.view.protocol.type.ProtocolTypeBrowseTab',
		'PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport',
		'PSAFS.view.sales.SalesAnalysisBrowseTab',
	],

	cls: 'container-overflow',
	layout: {
		overflowHandler: 'scroller',
		type: 'hbox',
		align: 'start'
	},

	/**
	 * @param {PSAFS.session.UserActionPermissionsOTO} permissions flat or composite structure
	 */
	updateToolbarPermissions: function (permissions) {
		this.callParent(arguments);
		if (permissions && BC.utils.BehaviorUtils.isEnabled(permissions.viewHomeDashboard)) {
			Ext.first('psafsMainTabPanel').openTab("psafsDashboardTab", !BC.startTabs);
		}

		if (BC.startTabs) {
			Ext.first('psafsMain').setStartTabs(BC.startTabs);
			BC.startTabs = null;
		}
	},

	height: 24,
	border: false,
	ui: 'main-navigation-toolbar',
	defaultButtonUI: 'main-menu-button',

	toolbarItems: [
		{
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.HOME,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewHomeDashboard.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsDashboardTab',
					isSingleInstance: true
				})
			}
		},
		//'-',
		{
			/* NOTES */
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.CUSTOMER_USER_NOTES,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerUserNotesPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsCustomerUserNotesTab'
				})
			}
		},
		//'-',
		{
			/* CUSTOMERS */
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.CUSTOMER,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsCustomerBrowseTab'
				})
			}
		},
		//'-',
		{
			/* CONTACT */
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.CONTACT,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewContactListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsContactBrowseTab'
				})
			}
		},
		//'-',
		{
			/* DEALERS */
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.DEALER,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewDealerListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsDealerBrowseTab'
				})
			}
		},
		//'-',
		{
			/* PROTOCOLS */
			xtype: 'button',
			text: PSAFS.i18n.text.PROTOCOLS,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openTab({
					xtype: 'psafsProtocolBrowseTab'
				})
			}
		},
		//'-',
		{
			/* PROTOCOL REQUEST DISCOUNT */
			xtype: 'button',
			text: PSAFS.i18n.text.REQUEST_FOR_DISCOUNT,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolRequestListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openProtocolRequestBrowseTab();
			}
		},
		//'-',
		{
			/* BONUS */
			xtype: 'button',
			text: PSAFS.i18n.text.component.toolbar.MenuToolbar.button.BONUS,
			permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewBonusListPermissionLevel.name,
			handler: function () {
				PSAFS.view.main.MainTabPanel.openBonusBrowseTab();
			}
		},
		//'-',
		{
			/* Sales*/
			xtype: 'button',
			text: PSAFS.i18n.text.component.toolbar.MenuToolbar.button.SALES,
			menu: {
				ui: 'navigation-toolbar-menu',
				defaults: {
					ui: 'main-submenu-button',
					textAlign: 'left'
				},
				plain: true,
				items: [
					{
						text: PSAFS.i18n.text.admin.menu.label.SALESANALYSIS,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewSalesAnalysisListPermissionLevel.name,
						handler: function () {
							PSAFS.MainTabPanel.openTab({ xtype: 'psafsSalesAnalysisBrowseTab' });
						}
					},
					{
						text: PSAFS.i18n.text.component.toolbar.MenuToolbar.button.BONUSPAYMENT,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewBonusPaymentListPermissionLevel.name,
						handler: function () {
							PSAFS.view.main.MainTabPanel.openBonusPaymentBrowseTab();
						}
					}
				]
			}

		},
		//'-',
		// {
		// 	/* TASKS */
		// 	xtype: 'button',
		// 	text: PSAFS.i18n.text.common.menu.label.TASK,
		// 	permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewTaskListPermissionLevel.name,
		// 	handler: function () {
		// 		showMandantNotYetImplementedWarning()
		// 	}
		// },
		// '-',
		// '-',
		{
			/* Sales*/
			xtype: 'button',
			text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.APPROVALWORKFLOWS,
			menu: {
				ui: 'navigation-toolbar-menu',
				defaults: {
					ui: 'main-submenu-button',
					textAlign: 'left'
				},
				plain: true,
				items: [{
					text: PSAFS.i18n.text.component.main.MainNavigationBar.menu.label.FINANCIALAPPROVAL,
					permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalListPermissionLevel.name,
					handler: function () {
						PSAFS.view.main.MainTabPanel.openTab({
							xtype: 'psafsFinancialApprovalBrowseTab'
						})
					}
				},
					{
						text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.PAYMENTTERMAPPROVAL,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerPaymentApprovalListPermissionLevel.name,
						handler: function () {
							PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerPaymentTermApprovalBrowseTab' })
						}
					}
				]
			}
		},
		//'-',
		{
			/* AUTHORIZATION */
			xtype: 'button',
			text: PSAFS.i18n.text.common.NorthHeaderPanel.button.AuthorizationBrowseTab.TEXT,
			menu: {
				ui: 'navigation-toolbar-menu',
				defaults: {
					ui: 'main-submenu-button',
					textAlign: 'left'
				},
				plain: true,
				items: [
					{
						text: PSAFS.i18n.text.component.main.MainNavigationBar.button.PROTOCOLDISCOUNTAUTHORIZATIONLIST,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolDiscountAuthorizationListPermissionLevel.name,
						handler: function () {
							PSAFS.view.main.MainTabPanel.openTab({
								xtype: 'psafsAuthorizationBrowseTab',
								viewModel: {
									data: {
										protocolAuthorizationType: PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name
									}
								}
							})
						}
					},
					{
						text: PSAFS.i18n.text.component.main.MainNavigationBar.button.PROTOCOLMARGINAUTHORIZATIONLIST,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolMarginAuthorizationListPermissionLevel.name,
						handler: function () {
							PSAFS.view.main.MainTabPanel.openTab({
								xtype: 'psafsAuthorizationBrowseTab',
								viewModel: {
									data: {
										protocolAuthorizationType: PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.MARGIN.name
									}
								}
							})
						}
					}
				]
			}
		},
		//'-',
		{
			/* REPORT */
			xtype: 'button',
			text: PSAFS.i18n.text.admin.menu.label.REPORTS,
			menu: {
				ui: 'navigation-toolbar-menu',
				defaults: {
					ui: 'main-submenu-button',
					textAlign: 'left'
				},
				plain: true,
				items: [
					{
						xtype: 'button',
						text: PSAFS.i18n.text.admin.menu.label.USERLOGINSTATISTICS,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.generateUserLoginStatisticsReportPermissionLevel.name,
						handler: function () {
							PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport.getViewModel().set('mandantContext', BC.userContext);
							PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport.show()
						}
					}
				]
			}
		},
		//'-',

		/* ADMIN */
		{
			/* ADMIN ITEMS */
			xtype: 'button',
			text: PSAFS.i18n.text.common.menu.label.ADMIN,
			menu: {
				ui: 'navigation-toolbar-menu',
				defaults: {
					ui: 'main-submenu-button',
					textAlign: 'left'
				},
				plain: true,
				items: [
					{
						text: PSAFS.i18n.text.text.admin.menu.label.SYSTEM_CONFIGURATION,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.text.admin.menu.label.MARKETSYSTEMCONFIGURATION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewMarketSystemConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsMarketSystemConfigurationBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.text.admin.menu.label.MARKETMANDANTSYSTEMCONFIGURATION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewMarketMandantSystemConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsMarketMandantSystemConfigurationBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.text.admin.menu.label.EXTERNAL_SYSTEM_CONFIGURATION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewExternalSystemConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsExternalSystemConfigurationBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.CAR_BRANDS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarBrandConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCarBrandBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.CAR_SEGMENTS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarSegmentConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsAdminCarSegmentBrowseTab' })
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.EMAIL_TEMPLATE_CONFIGURATIONS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewEmailTemplateConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openEmailTemplateConfigurationListBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.EMAILNOTIFICATIONCONFIGURATION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewEmailNotificationConfigurationListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openEmailNotificationConfigurationBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.CENTRALACCOUNTLIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCentralAccountListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openCentralAccountListBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.SECURITY_ACTION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewSecurityActionListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openSecurityActionBrowseTab();
									}
								}
							]
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.COMMERCIAL_POLICY,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.admin.menu.label.CAR_MODEL,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarModelListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCarModelBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.CAR_MODEL_SET,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarModelSetListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCarModelSetBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.CAP_REFERENCE,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCapReferenceListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCapReferencesBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.PROMO_CODES_GROUPS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoCodeGroupListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsPromoCodeGroupBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.PROMO_CODES1,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoCodeListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsPromoCodeBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.SUBSUBCHANNEL,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewSubSubChannelListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsSubSubChannelBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.admin.menu.label.PROTOCOLACCOUNTINGDEFINITION,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolAccountingDefinitionListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsProtocolAccountingDefinitionBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.PROTOCOL_TYPES1,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolTypeListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsProtocolTypeBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.BASE_CONDITIONS1,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolBaseConditionListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsProtocolBaseConditionBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.ScoringGroupListPermissionLevel.TEXT,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewScoringGroupListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsScoringGroupBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.viewScoringKpiValueListPermissionLevel.BUTTON,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewScoringKpiValueListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsScoringKpiValueBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.viewProtocolSolicitationAnalysisDataPermissionLevel.BUTTON,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolSolicitationAnalysisDataPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsSolicitationRequestAnalysisTab' });
									}
								},
							]
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.USER_AND_PORTFOLIOS,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.admin.menu.label.USERS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewUserListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsAdminDetailTab' });
									}
								},
								{
									text: PSAFS.i18n.text.KAM_DISTRICTS1,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewKamDistrictListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsKamDistrictBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.DEALER_SALES_AREA,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewDealerSalesAreaListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openSalesAreaBrowseTab(PSAFS.EnumMetadata.system.SalesAreaType.constants.DEALER);
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.ZONE_MANAGER_SALES_AREA,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewZoneManagerSalesAreaListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openSalesAreaBrowseTab(PSAFS.EnumMetadata.system.SalesAreaType.constants.ZONE_MANAGER);
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.F2M_LEASER_SALES_AREA,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewF2mLeaserSalesAreaListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openSalesAreaBrowseTab(PSAFS.EnumMetadata.system.SalesAreaType.constants.F2M);
									}
								}
							]
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.ACCOUNT_SETTINGS,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.PAYMENTTERMAPPROVAL1,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPaymentTermApprovalTypePermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsPaymentTermApprovalTypeBrowseTab' })
									}
								},
								{
									text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.PAYMENTTERMLEADTIME,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPaymentTermLeadTimeListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsPaymentTermLeadTimeBrowseTab' })
									}
								},
								{
									text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.PAYMENTTERMLEADTIMETYPE,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPaymentTermLeadTimeTypeListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsPaymentTermLeadTimeTypeBrowseTab' })
									}
								},
								{
									text: PSAFS.i18n.text.main.mainNavigationBar.adminItems.button.INDUSTRIALSECTORS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerBranchListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerBranchListBrowseTab' })
									}
								},
								{
									text: PSAFS.i18n.text.main.mainNavigationBar.label.CUSTOMERORIGIN,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerOriginListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsCustomerOrigin' })
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.IMPORT_CUSTOMER_SUBSIDIARIES,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.importCustomerSubsidiaryGlobalDataPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsImportCustomerSubsidiariesDialog' }).show();
									}
								}
							]
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.PROTOCOL_SETTINGS,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.ADDITIONAL_BENEFITS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewBenefitListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsBenefitBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.FIX_OVERLAPPING_PROTOCOLS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.fixOverlappingProtocolsPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsProtocolOverlappingFixConfigurationDialog' }).show();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.MARK_PROTOCOLS_FOR_EXPORT,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.bulkScheduleExternalSystemProtocolDataExportPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsProtocolMarkExportDialog' }).show();
									}
								}
							]
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.FAW_SETTINGS,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.FINANCIAL_APPROVAL_TYPE_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalTypeListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsFinancialApprovalTypes' });
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEWFINANCIALAPPROVALAUTHORIZATIONRULE,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalAuthorizationRuleListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalAuthorizationRuleBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalDocumentTypeListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalDocumentTypeBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalRequestTypeListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalRequestTypeBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalTooltipListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalTooltipBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEW_FINANCIAL_APPROVAL_USER_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalUserListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalUsersBrowseTab();
									}
								},
								{
									text: PSAFS.i18n.text.component.main.MainNavigationBar.button.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewFinancialApprovalEmailNotificationListPermissionLevel.name,
									handler: function () {
										PSAFS.view.main.MainTabPanel.openFinancialApprovalEmailNotificationListBrowseTab();
									}
								}
							]
						}
					},
					{
						text: PSAFS.i18n.text.component.main.MainNavigationBar.button.MASS_UPDATES,
						permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewProtocolMassOperationListPermissionLevel.name,
						handler: function () {
							PSAFS.MainTabPanel.openTab({ xtype: 'psafsMassOperationBrowseTab' });
						}
					},
					{
						text: PSAFS.i18n.text.text.admin.menu.label.INTERFACE_MANAGEMENT,
						menu: {
							ui: 'navigation-toolbar-menu',
							defaults: {
								ui: 'main-submenu-button',
								textAlign: 'left'
							},
							plain: true,
							items: [
								{
									text: PSAFS.i18n.text.admin.menu.label.EXTERNALSYSTEMEXPORTLOG,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewExternalSystemLogListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({ xtype: 'psafsExternalSystemLogBrowseTab' });
									}
								},
								{
									text: PSAFS.i18n.text.menu.label.JOBS,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.viewQuartzJobListPermissionLevel.name,
									handler: function () {
										PSAFS.MainTabPanel.openTab({
											xtype: 'bcqrzQuartzJobBrowseTab',
											viewModel: {
												data: {
													controllerUrl: 'admin'
												}
											}
										});
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.SCHEDULE_RECLID_DATA_EXPORT,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.scheduleExternalSystemDataExportPermissionLevel.name,
									handler: function () {
										Ext.create({ xtype: 'psafsExternalSystemExportSchedulerDialog', }).show();
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.SCHEDULE_FAD_DATA_EXPORT,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.scheduleFadInitDataExportPermissionLevel.name,
									handler: function () {
										Ext.MessageBox.confirm(PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.PROCESS_TITLE, PSAFS.i18n.text.admin.msg.EXPORTCONFIRMTEXT, function (btn) {
											if (btn === 'yes') {
												BC.utils.TaskUtils.runAsyncTaskProcess({
													statusInterval: 2000,
													processTitle: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.PROCESS_TITLE,
													refreshType: 'wait',
													requestConfig: {
														url: 'extsys/readScheduleExternalFadDataExportAsyncProcess.json'
													},
													finishCallbackFn: function (result, success) {
														if (success) {
															BC.utils.MessageUtils.showMsgBox({
																type: BC.utils.MessageUtils.types.INFO,
																msg: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.PROCESS_DONE_MSG
															});
														}
													}
												});
											}
										});
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.IMPORT_EXTERNAL_FAD_DATA,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.importExternalFadDataPermissionLevel.name,
									handler: function () {
										this.up('psafsMainNavigationBar').importHandlerFn('admin/readImportExternalFadDataAsyncProcess.json', PSAFS.i18n.text.mainNavigationBar.fadimport.PROCESSTEXT, PSAFS.i18n.text.mainNavigationBar.fadimport.PROCESSTITLE, PSAFS.i18n.text.mainNavigationBar.fadimport.SUCESSTEXT);
									}
								},
								{
									text: PSAFS.i18n.text.MainNavigationBar.button.EXPORT_C1ST_INIT_DATA,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.exportC1stInitDataPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsExportC1stInitDataDialog' }).show();
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.EXPORTPROTOCOLCOMMERCIALPOLICY,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.exportProtocolCommercialPolicyDataPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsExportProtocolCommercialPolicyDialog' }).show();
									}
								},
								{
									text: PSAFS.i18n.text.mainNavigationBar.button.IMPORTPROTOCOLCOMMERCIALPOLICY,
									permissionName: PSAFS.modelGen.session.UserActionPermissionsOTOModel.metadata.importProtocolCommercialPolicyDataPermissionLevel.name,
									handler: function () {
										this.lookupController().getView().add({ xtype: 'psafsImportProtocolCommercialPolicyDialog' }).show();
									}
								}
							]
						}
					},

				]
			}
		}
	],

	importHandlerFn: function (url, processText, processTitle, successMsg) {

		Ext.MessageBox.confirm(processTitle, PSAFS.i18n.text.admin.msg.IMPORTCONFIRMTEXT, function (btn) {
			if (btn === 'yes') {
				PSAFS.utils.RequestUtils.sendProcessAsyncRequest({
					url: url,
					params: {
						userContext: BC.userContext
					},
					processText: processText,
					processTitle: processTitle,
					statusInterval: 3000,
					refreshType: 'progress',
					finishCallbackFn: function (result, success) {
						if (success) {
							BC.utils.MessageUtils.showMsgBox({
								type: BC.utils.MessageUtils.types.INFO,
								msg: successMsg
							});
						}
					}
				});
			}
		});
	},


	exportHandlerFn: function (url, processTitle) {

		Ext.MessageBox.confirm(processTitle, PSAFS.i18n.text.admin.msg.EXPORTCONFIRMTEXT, function (btn) {
			if (btn === 'yes') {
				PSAFS.utils.RequestUtils.sendProcessAsyncRequest({
					url: url,
					params: {
						userContext: BC.userContext
					},
					processText: BC.i18n.text.common.msg.docGeneration.TEXT,
					processTitle: processTitle,
					statusInterval: 3000,
					refreshType: 'progress',
					finishCallbackFn: function (result, success) {
						if (success) {
							if (result.data) {
								BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
									docId: result.data
								}, true, { mandantContext: BC.userContext });
							} else {
								BC.utils.MessageUtils.showMsgBox({
									type: BC.utils.MessageUtils.types.INFO,
									msg: "Done"
								});
							}
						}
					}
				});
			}
		});
	}
});