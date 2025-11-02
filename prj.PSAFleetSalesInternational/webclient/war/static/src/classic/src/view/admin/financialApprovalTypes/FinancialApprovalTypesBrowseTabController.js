/**
 * Financial Approval Types Controller
 *
 * @author bretislav.kindl
 * @since 04.07.2022
 */
Ext.define('PSAFS.view.admin.financialApprovalTypes.FinancialApprovalTypesBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalTypesController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel',
		'PSAFS.view.admin.financialApprovalTypes.detail.FinancialApprovalTypeDetail'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.finance.approval.type.FinancialApprovalTypeBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.finance.approval.type.FinancialApprovalTypeBrowseViewOTOModel.metadata.financialApprovalInternationalTypeCreationPermissionLevel.name, d.financialApprovalInternationalTypeCreationPermissionLevel);
	},

	onBtnDetail: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.finance.approval.type.FinancialApprovalTypeItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			financialApprovalTypeId = Ext.isObject(data) ? data.financialApprovalTypeId : null;

		this.onOpenFinancialApprovalTypeDetailTab(BC.utils.BehaviorUtils.modes.view, financialApprovalTypeId);
	},

	onBtnCreate: function (){
		this.onOpenFinancialApprovalTypeDetailTab(BC.utils.BehaviorUtils.modes.create, null);
	},

	onOpenFinancialApprovalTypeDetailTab: function (mode, financialApprovalTypeId) {
		PSAFS.MainTabPanel.openTab({
				xtype: 'psafsFinancialApprovalTypeDetail',
				viewModel: {
					data: {
						financialApprovalTypeId: financialApprovalTypeId,
						tabMode: mode
					}
				}
			}
		);
	},
});