/**
 * Financial Approval Document Type - BrowseTab - Controller
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.documentType.browse.FinancialApprovalDocumentTypeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalDocumentTypeBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel',
		'PSAFS.view.admin.financialApproval.documentType.dialog.FinancialApprovalDocumentTypeDialog'
	],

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
			xtype: 'psafsFinancialApprovalDocumentTypeDialog',
			viewModel: {
				data: {
					documentTypeId: id,  //'D:dfa_financial_approval_authorization_rule.financial_approval_authorization_rule_id:1'
					dialogMode: mode,
				}
			},
			listeners: {
				datachanged: 'onDocumentTypeDialogDataChanged'
			}
		}).show();
	},

	/**
	 *
	 * @param {BC.data.GridStore} store
	 * @param {BC.modelGen.request.RequestResponseOTOModel} data
	 */
	onGridStoreResponseData: function (store, data) {
		const m = PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel.metadata;

		/** @type {PSAFS.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTO} */
		const d = data.data;

		this.getViewModel().set(PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel.metadata.financialApprovalDocumentTypeCreationPermissionLevel.name, d.financialApprovalDocumentTypeCreationPermissionLevel);
		this.getViewModel().set(PSAFS.modelGen.admin.finance.document.FinancialApprovalDocumentTypeBrowseViewOTOModel.metadata.financialApprovalDocumentTypeListExportPermissionLevel.name, d.financialApprovalDocumentTypeListExportPermissionLevel);

	},

	onDocumentTypeDialogDataChanged: function () {
		this.getStore('gridStore').reload();
	}

});