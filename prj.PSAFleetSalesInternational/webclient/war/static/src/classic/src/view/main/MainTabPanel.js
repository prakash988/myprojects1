/**
 * MainTabPanel
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('PSAFS.view.main.MainTabPanel', {
		extend: 'BC.view.tab.TabPanel',
		alias: 'widget.psafsMainTabPanel',

	requires: [
		'BC.plugin.RefreshManagerPlugin',
		'BC.utils.BehaviorUtils',
		'PSAFS.component.bonus.grid.BonusGrid',
		'PSAFS.component.grid.bonus.BonusPaymentGrid',
		'PSAFS.component.grid.protocol.ProtocolGrid',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel',
		'PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTab',
		'PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTab',
		'PSAFS.view.admin.model.CarModelDetailTab2',
		'PSAFS.view.admin.salesArea.SalesAreaBrowseTab',
		'PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTab',
		'PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTab',
		'PSAFS.view.bonus.browse.BonusBrowseTab',
		'PSAFS.view.bonus.detail.BonusDetailTab',
		'PSAFS.view.bonus.payment.browse.BonusPaymentBrowseTab',
		'PSAFS.view.dashboard.DashboardTab', //must be included
		'PSAFS.view.dealer.DealerDetailTab',
		'PSAFS.view.finance.approval.detail.FinancialApprovalDetail',
		'PSAFS.view.protocol.massOperation.detail.MassOperationDetailTab',
		'PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab',
		'PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTab',
		'PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab',
		'PSAFS.view.admin.financialApproval.requestType.browse.FinancialApprovalRequestTypeBrowseTab',
		'PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTab',
		'PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail',
		'PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTab',
		'PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTab',
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.NewCustomerWizard',
		'PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTab',
		'PSAFS.view.finance.approval.authorizationRule.browse.FinancialApprovalAuthorizationRuleBrowseTab',
		'PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTab',
		'PSAFS.view.protocol.ProtocolBrowseTab',
		'PSAFS.view.protocol.ProtocolRequestBrowseView',
		'PSAFS.view.protocol.authorization.AuthorizationBrowseTab',
		'PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTab',
		'PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTab',
		'PSAFS.view.protocol.detail.ProtocolDetailTab',
		'PSAFS.view.protocol.protocolHistory.ProtocolHistory',
		'PSAFS.view.protocol.scoringGroup.browse.ScoringGroupBrowseTab',
		'PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTab',
		'PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTab',
		'PSAFS.view.protocol.type.ProtocolTypeDetailTab'
	],

	flex: 1,

		tabBarHeaderPosition: undefined,   //seems to be working better than settings from BC.view.tab.TabPanel

		plugins: [{
			ptype: 'bcRefreshManagerPlugin',
			id: 'bcRefreshManagerPluginId',
			xtypeDependencyMap: {
				psafsContactDetailTab: 'psafsContactBrowseTab',
				psafsCustomerDetailTab: ['psafsCustomerBrowseTab', 'psafsContractBrowseTab', 'psafsCustomerCarBonusBrowseTab', 'psafsContactBrowseTab'],
				psafsDealerDetailTab: ['psafsDealerBrowseTab', 'psafsContactBrowseTab'],
				psafsCarModelSetDetailTab: 'psafsCarModelSetBrowseTab',
				psafsCarModelDetailTab: 'psafsCarModelBrowseTab',
				psafsProtocolDetailTab: ['psafsProtocolBrowseTab', 'psafsProtocolRequestBrowseTab', 'psafsCustomerDetailTab', 'psafsProtocolRequestBrowseView'],
				psafsProtocolTypeDetailTab: 'psafsProtocolTypeBrowseTab',
				psafsProtocolBaseConditionDetailTab: 'psafsProtocolBaseConditionBrowseTab',
				psafsNewCustomerWizard: 'psafsCustomerBrowseTab',
				psafsCarModelDetailTab2: 'psafsCarModelBrowseTab',
				psafsBonusDetailTab: 'psafsBonusBrowseTab',
				psafsBonusPaymentExportSelectionBrowseTab: ['psafsBonusPaymentBrowseTab', 'psafsBonusPaymentBrowseSubTab'],
				psafsFinancialApprovalDetail: 'psafsFinancialApprovalBrowseTab',
				psafsFinancialApprovalTypeDetail: 'psafsFinancialApprovalTypes',
				psafsProtocolSolicitationDetailTab: 'psafsCustomerDetailTab',
				psafsScoringGroupDetailTab: 'psafsScoringGroupBrowseTab',
				psafsMassOperationDetailTab: 'psafsMassOperationBrowseTab'
			},
			eventDependencyMap: {
				datachanged: 'refresh'
			}
		}],

		header: {
			height: 0,
			title: {
				hidden: true,
				flex: 0
			}
		},

		singleton: true,

		/**
		 * Opens a tab in this tab panel and makes it active.
		 *
		 * @param {Object/String} tabConfig - Config of the tab to be opened. If a string is passed, it is taken as an xtype.
		 * @param {Boolean} [dontSetActive=false] - `true` to skip activating the newly opened tab
		 */
		openTab: function (tabConfig, dontSetActive) {
			var mandantUI = 'navigation-tab-panel';

			PSAFS.view.main.MainTabPanel.setUI(mandantUI);
			PSAFS.view.main.MainTabPanel.getTabBar().setUI(mandantUI);

			return this.callParent(arguments);
		},

		listeners: {
			render: function () {
				var mandantUI = 'navigation-tab-panel';
				PSAFS.view.main.MainTabPanel.getTabBar().setUI(mandantUI);
			}
		},

		//open particular tab ----------------------------------------------------------------------------------------

		/**
		 * Opens customer's detail tab
		 * @param {String} customerId
		 * @param {String} defaultActiveTabPermissionName @link {PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata} "viewCustomer...PermissionLevel"
		 */
		openCustomerDetailTab: function (customerId, defaultActiveTabPermissionName = PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerProtocolListPermissionLevel.name) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsCustomerDetailTab',
				viewModel: {
					data: {
						customerId: customerId,
						//TODO: JSLIB-291
						//defaultActiveTabPermissionName: defaultActiveTabPermissionName
					}
				}
			});
		},

		/**
		 * Opens ProtocolBrowseTab
		 * @param {String} customerId
		 * @param {Object/String} browseGridConfig
		 */
		openProtocolBrowseTab: function (customerId = null, browseGridConfig = PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolBrowseTab',
				items: [
					{
						xtype: 'psafsProtocolGrid',
						viewModel: {
							data: {
								customerId: customerId,
								gridConfig: browseGridConfig
							}
						}
					}
				]
			});
		},

		openProtocolRequestBrowseTab: function (browseGridConfig = PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name, responsibleUserId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolRequestBrowseView',
				viewModel: {
					data: {
						gridConfig: browseGridConfig,
						responsibleUserId: responsibleUserId
					}
				}
			});
		},

		/**
		 * Opens openNewProtocolDetailTab in "edit" mode
		 * @param {String} customerId
		 */
		openNewProtocolDetailTab: function (customerId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolDetailTab',
				viewModel: {
					data: {
						customerId: customerId,
						tabMode: BC.utils.BehaviorUtils.modes.create
					}
				}
			});
		},

		/**
		 * Opens openProtocolDetailTab in "view" mode
		 * @param {String} protocolId
		 */
		openProtocolDetailTab: function (protocolId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolDetailTab',
				viewModel: {
					data: {
						protocolId: protocolId,
						tabMode: BC.utils.BehaviorUtils.modes.view
					}
				}
			});
		},

		/**
		 * Opens openProtocolHistoryDetailTab
		 * @param {String} protocolId
		 * @param {String} protocolCode
		 */
		openProtocolHistoryDetailTab: function (protocolId, protocolCode) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolHistory',
				viewModel: {
					data: {
						protocolId: protocolId,
						protocolCode: protocolCode,
						tabMode: BC.utils.BehaviorUtils.modes.view
					}
				}
			});
		},

		/**
		 * Opens ProtocolDetailTab with activated requested protocol-request subTab
		 * @param {String} protocolId
		 * @param {String} protocolRequestId
		 */
		openProtocolRequestDetailTab: function (protocolId, protocolRequestId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolDetailTab',
				viewModel: {
					data: {
						protocolId: protocolId,
						protocolRequestId: protocolRequestId
					}
				}
			});
		},

		/**
		 * Opens FAW Detail
		 * @param {String}  financialApprovalId
		 */
		openFinancialApprovalDetail: function (financialApprovalId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalDetail',
				viewModel: {
					data: {
						financialApprovalId: financialApprovalId
					}
				}
			});
		},

		/**
		 * Opens ProtocolType detail
		 * @param {String} protocolTypeId
		 * @param {string} mode - item of @link {BC.utils.BehaviorUtils.modes}
		 */
		openProtocolTypeDetail: function (protocolTypeId = null, mode = BC.utils.BehaviorUtils.modes.view) {
			this.openTab({
					xtype: 'psafsProtocolTypeDetailTab',
					viewModel: {
						data: {
							protocolTypeId: protocolTypeId,
							subTabMode: mode
						}
					}
				}
			)
		},

		/**
		 *
		 * @param {String} [protocolBaseConditionId]
		 * @param {String} [mode]
		 * @param {String} [defaultActiveTabPermissionName]
		 * @param	{String} [protocolMassOperationId]
		 * @constructor
		 */
		openProtocolBaseCondition: function (protocolBaseConditionId = null, mode = BC.utils.BehaviorUtils.modes.view, defaultActiveTabPermissionName, protocolMassOperationId=null ) {
			this.openTab({
					xtype: 'psafsProtocolBaseConditionDetailTab',
					viewModel: {
						data: {
							protocolBaseConditionId: protocolBaseConditionId,
							baseConditionTabMode: mode,
							defaultActiveTabPermissionName: defaultActiveTabPermissionName,
							protocolMassOperationId: protocolMassOperationId
						}
					}
				}
			)
		},

		newCustomerWizardConfig: {
			xtype: 'psafsNewCustomerWizard',
			listeners: {
				'datachanged': function (cmp) {
					const plugin = cmp.up('psafsMainTabPanel').getPlugin('bcRefreshManagerPluginId');
					if (plugin) {
						plugin.onHandleEventDependency('refresh', cmp);
					}
				}
			}
		},

		getNewCustomerWizard: function () {
			return this.newCustomerWizardConfig;
		},

		/**
		 *
		 * @param {String} dealerId
		 */
		openDealerDetailTab: function (dealerId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsDealerDetailTab',
				viewModel: {
					data: {
						dealerId: dealerId
					}
				}
			});
		},

		/**
		 * Opens BonusBrowseTab
		 * @param {String} customerId
		 * @param {Object/String} browseGridConfig
		 */
		openBonusBrowseTab: function (customerId = null, browseGridConfig = PSAFS.EnumMetadata.grid.BonusGridViewType.constants.DEFAULT.name) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsBonusBrowseTab',
				items: [
					{
						xtype: 'psafsBonusGrid',
						viewModel: {
							data: {
								customerId: customerId,
								gridConfig: browseGridConfig
							}
						}
					}
				]
			});
		},

		/**
		 * Opens BonusDetailTab in "view" mode
		 * @param {String} bonusId
		 */
		openBonusDetailTab: function (bonusId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsBonusDetailTab',
				viewModel: {
					data: {
						bonusId: bonusId,
						tabMode: BC.utils.BehaviorUtils.modes.view
					}
				}
			});
		},

		/**
		 * Opens NewBonusDetailTab in "edit" mode
		 * @param {String} customerId
		 */
		openNewBonusDetailTab: function (customerId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsBonusDetailTab',
				viewModel: {
					data: {
						customerId: customerId,
						tabMode: BC.utils.BehaviorUtils.modes.create
					}
				}
			});
		},

		/**
		 * Opens BonusPaymentBrowseTab
		 * @param {String} customerId
		 * @param {String} protocolId
		 * @param {String} bonusId
		 * @param {Object/String} browseGridConfig
		 */
		openBonusPaymentBrowseTab: function (customerId = null, protocolId = null, bonusId = null, browseGridConfig = PSAFS.EnumMetadata.grid.BonusPaymentGridViewType.constants.DEFAULT.name) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsBonusPaymentBrowseTab',
				items: [
					{
						xtype: 'psafsBonusPaymentGrid',
						viewModel: {
							data: {
								customerId: customerId,
								protocolId: protocolId,
								bonusId: bonusId,
								gridConfig: browseGridConfig
							}
						}
					}
				]
			});
		},

		/**
		 * Opens BonusPaymentBrowseTab
		 * @param {String} customerId
		 * @param {String} protocolId
		 * @param {String} bonusId
		 * @param {String} transactionId
		 * @param {Object/String} browseGridConfig
		 */
		openBonusPaymentExportSelectionBrowseTab: function (customerId = null, protocolId = null, bonusId = null, transactionId = null, browseGridConfig = PSAFS.EnumMetadata.grid.BonusPaymentExportSelectionGridViewType.constants.DEFAULT.name) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsBonusPaymentExportSelectionBrowseTab',
				viewModel: {
					data: {
						customerId: customerId,
						protocolId: protocolId,
						bonusId: bonusId,
						transactionId: transactionId,
						gridConfig: browseGridConfig
					}
				}
			});
		},

		/**
		 * Opens Sales Area Browse Tab
		 * @param {{itemCode: string, name: string, text: string}} salesAreaType
		 */
		openSalesAreaBrowseTab: function (salesAreaType) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsSalesAreaBrowseTab',
				viewModel: {
					data: {
						salesAreaType: salesAreaType
					}
				}
			});
		},

		/**
		 * Opens AuthorizationBrowseTab
		 * @param {String} protocolAuthorizationType
		 * @param {String} protocolAuthorizationId
		 * @param {String} protocolAuthorizationRestrictionId
		 */
		openAuthorizationBrowseTab: function (protocolAuthorizationType, protocolAuthorizationId = null, protocolAuthorizationRestrictionId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsAuthorizationBrowseTab',
				viewModel: {
					data: {
						protocolAuthorizationId: protocolAuthorizationId,
						protocolAuthorizationRestrictionId: protocolAuthorizationRestrictionId,
						protocolAuthorizationType: protocolAuthorizationType
					}
				}
			});
		},

		/**
		 * Opens AuthorizationInconsistencyBrowseTab
		 * @param {String} protocolAuthorizationId
		 */
		openAuthorizationInconsistencyBrowseTab: function (protocolAuthorizationId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsAuthorizationInconsistencyBrowseTab',
				viewModel: {
					data: {
						protocolAuthorizationId: protocolAuthorizationId
					}
				}
			});
		},

		/**
		 * Opens "Car Model" - detail tab
		 * @param {String} carModelId
		 */
		openCarModelDetailTab: function (carModelId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsCarModelDetailTab2',
				viewModel: {
					data: {
						carModelId: carModelId
					}
				}
			});
		},

		/**
		 * Opens "Financial Approval" - browseTab
		 */
		openFinancialApprovalBrowseTab: function (browseGridConfig = PSAFS.EnumMetadata.grid.FinancialApprovalGridViewType.constants.DEFAULT.name, financialApprovalAuthorizationGroupId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalBrowseTab',
				viewModel: {
					data: {
						gridConfig: browseGridConfig,
						financialApprovalAuthorizationGroupId: financialApprovalAuthorizationGroupId
					}
				}
			});
		},

		/**
		 * Opens "Financial Approval Type" - detail tab
		 * @param {String} sourceFinancialApprovalTypeId
		 * @param mode
		 */
		openFinancialApprovalTypeDetailTab: function (sourceFinancialApprovalTypeId, mode = BC.utils.BehaviorUtils.modes.view) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalTypeDetail',
				viewModel: {
					data: {
						sourceFinancialApprovalTypeId: sourceFinancialApprovalTypeId,
						tabMode: mode
					}
				}
			});
		},

		/**
		 * Opens "Financial Approval Authorization Rule" - browseTab
		 */
		openFinancialApprovalAuthorizationRuleBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalAuthorizationRuleBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval DocumentType" - browseTab
		 */
		openFinancialApprovalDocumentTypeBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalDocumentTypeBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval RequestType" - browseTab
		 */
		openFinancialApprovalRequestTypeBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalRequestTypeBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval Tooltip" - browseTab
		 */
		openFinancialApprovalTooltipBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalTooltipBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval Users" - browseTab
		 */
		openFinancialApprovalUsersBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalUsersBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval EmailNotificationList" - browseTab
		 */
		openFinancialApprovalEmailNotificationListBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalEmailNotificationBrowseTab',
			});
		},

		/**
		 * Opens "Financial Approval Email Configuration List" - browseTab
		 */
		openEmailTemplateConfigurationListBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsEmailTemplateConfigurationBrowseTab',
			});
		},

		/**
		 * Opens "Email Notification Configuration" - browseTab
		 */
		openEmailNotificationConfigurationBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsEmailNotificationConfigurationBrowseTab',
			});
		},

		/**
		 * Opens "Security action" - browseTab
		 */
		openSecurityActionBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsSecurityActionBrowseTab',
			});
		},

		/**
		 * Opens "Central Account List" - browseTab
		 */
		openCentralAccountListBrowseTab: function () {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsCentralAccountListBrowseTab',
			});
		},

		/**
		 * Opens "Protocol Solicitation" - DetailTab
		 */
		openProtocolSolicitationDetailTab: function (customerId, dealerId, mode = BC.utils.BehaviorUtils.modes.view) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsProtocolSolicitationDetailTab',
				viewModel: {
					data: {
						customerId: customerId,
						dealerId: dealerId,
						tabMode: mode
					}
				}
			});
		},

		/**
		 * Opens "Payment Term Approval" - BrowseTab
		 */
		openPaymentTermApprovalBrowseTab: function (customerPaymentTermApprovalId = null) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsCustomerPaymentTermApprovalBrowseTab',
				viewModel: {
					data: {
						customerPaymentTermApprovalId: customerPaymentTermApprovalId
					}
				}
			});
		},

		/**
		 * Opens ScoringGroup DetailTab in a given mode
		 * @param {String} scoringGroupId
		 * @param {String} [tabMode] a behavior mode
		 */
		openScoringGroupDetailTab: function (scoringGroupId, tabMode = BC.utils.BehaviorUtils.modes.view) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsScoringGroupDetailTab',
				viewModel: {
					data: {
						scoringGroupId: scoringGroupId,
						scoringGroupTabMode: tabMode
					}
				}
			});
		},

		/**
		 * Opens Solicitation Request Analysis Tab

		 * @param {String} mode a behavior mode
		 */
		openSolicitationRequestAnalysisTab: function (mode = BC.utils.BehaviorUtils.modes.view) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsSolicitationRequestAnalysisTab',
				viewModel: {
					data: {
						tabMode: mode
					}
				}
			});
		},

		/**
		 * Opens Mass Operation Detail Tab
		 * @param protocolMassOperationId protocolMassOperationId
		 */
		openMassOperationDetailTab: function (protocolMassOperationId) {
			PSAFS.MainTabPanel.openTab({
				xtype: 'psafsMassOperationDetailTab',
				viewModel: {
					data: {
						protocolMassOperationId: protocolMassOperationId
					}
				}
			});
		},

	},

	function () {
		PSAFS.MainTabPanel = this;
	}
);