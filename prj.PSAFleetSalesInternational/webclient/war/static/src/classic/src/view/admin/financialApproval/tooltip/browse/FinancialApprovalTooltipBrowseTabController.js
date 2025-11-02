/**
 * Financial Approval Tooltip Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 11.10.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.tooltip.browse.FinancialApprovalTooltipBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalTooltipBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTOModel',
		'PSAFS.view.admin.financialApproval.tooltip.dialog.FinancialApprovalTooltipDialog'
	],

	onRefresh: function () {
		this.getStore('gridStore').reload();
	},

	/**
	 *
	 * @param {BC.data.GridStore} store
	 * @param {BC.modelGen.request.RequestResponseOTOModel} data
	 */
	onGridStoreResponseData: function (store, data) {
		const m = PSAFS.modelGen.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTOModel.metadata;

		/** @type {PSAFS.admin.finance.tooltip.FinancialApprovalTooltipBrowseViewOTO} */
		const d = data.data;

		this.getViewModel().set(m.financialApprovalTooltipCreationPermissionLevel.name, d.financialApprovalTooltipCreationPermissionLevel);

	},

	onItemdblclick: function () {
		this.onDetailClick();
	},

	onDetailClick: function () {
		const me = this,
			vm = me.getViewModel();
		this.onOpenDetail(vm.get('selectedRecord.financialApprovalTooltipId'));
	},

	onOpenDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view) {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsFinancialApprovalTooltipDialog',
			viewModel: {
				data: {
					financialApprovalTooltipId: id,
					dialogMode: mode,
				}
			},
		});
		dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
	},

	onNewClick: function () {
		const me = this,
			vm = me.getViewModel();
		this.onOpenDetail(null, BC.utils.BehaviorUtils.modes.create);
	},
});