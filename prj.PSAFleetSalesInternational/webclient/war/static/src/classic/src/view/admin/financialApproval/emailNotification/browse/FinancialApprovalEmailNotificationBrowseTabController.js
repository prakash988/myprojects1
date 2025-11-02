/**
 * Financial Approval Email Notification - BrowseTab - Controller
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalEmailNotificationBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel',
		'PSAFS.view.admin.financialApproval.emailNotification.dialog.FinancialApprovalEmailNotificationDialog'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {Ext.view.View} component
	 * @param {Ext.data.Model} record
	 */
	onItemdblclick: function (component, record) {
		this.showDetail(record.getId());
	},

	/**
	 * @param {Ext.button.Button} component
	 */
	onNewClick: function (component) {
		this.showDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.button.Button} component
	 */
	onDetailClick: function (component) {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	/**
	 *
	 * @param {String} id
	 * @param {mode} mode
	 */
	showDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view) {
		this.getView().add({
			xtype: 'psafsFinancialApprovalEmailNotificationDialog',
			viewModel: {
				data: {
					emailNotificationId: id,  //'D:dfa_financial_approval_authorization_rule.financial_approval_authorization_rule_id:1'
					dialogMode: mode,
				}
			},
			listeners: {
				datachanged: 'onEmailNotificationDialogDataChanged'
			}
		}).show();
	},

	/**
	 *
	 * @param {BC.data.GridStore} store
	 * @param {BC.modelGen.request.RequestResponseOTOModel} data
	 */
	onGridStoreResponseData: function (store, data) {
		const m = PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel.metadata;

		/** @type {PSAFS.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTO} */
		const d = data.data;

		this.getViewModel().set(PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel.metadata.financialApprovalEmailNotificationCreationPermissionLevel.name, d.financialApprovalEmailNotificationCreationPermissionLevel);
		this.getViewModel().set(PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel.metadata.financialApprovalEmailNotificationListExportPermissionLevel.name, d.financialApprovalEmailNotificationListExportPermissionLevel);

	},

	onEmailNotificationDialogDataChanged: function () {
		this.getStore('gridStore').reload();
	}

});