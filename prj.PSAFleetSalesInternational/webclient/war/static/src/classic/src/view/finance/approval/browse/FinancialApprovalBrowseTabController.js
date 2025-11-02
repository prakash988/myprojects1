/**
 * Financial Approval Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 13.05.2022
 */
Ext.define('PSAFS.view.finance.approval.browse.FinancialApprovalBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel',
		'PSAFS.view.customer.new.SimplifiedCustomerCreationDialog',
		'PSAFS.view.finance.approval.browse.FinancialApprovalCustomerSelectionDialog',
		'PSAFS.view.finance.approval.detail.FinancialApprovalDetail',
		'PSAFS.view.main.MainTabPanel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.finance.approval.FinancialApprovalBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel.metadata.financialApprovalCreationPermissionLevel.name,
			d.financialApprovalCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel.metadata.financialApprovalListExportPermissionLevel.name,
			d.financialApprovalListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.finance.approval.FinancialApprovalBrowseViewOTOModel.metadata.financialApprovalReportGenerationPermissionLevel.name,
			d.financialApprovalReportGenerationPermissionLevel
		);
	},

	onNewApproval: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		vm.set('selectedClient', null);
		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/readFinancialApprovalCustomerSelection.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.finance.approval.FinancialApprovalCustomerSelectionOTO} data
					 */
					const data = result.data;

					if (result.success && data) {
						vm.set('simplifiedCustomerCreationPermissionLevel', data.simplifiedCustomerCreationPermissionLevel);
						let dlg = v.add({
							xtype: 'psafsFinancialApprovalCustomerSelectionDialog'
						});
						dlg.show();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancelDialog: function (cmp) {
		cmp.up('psafsFinancialApprovalCustomerSelectionDialog').destroy();
	},

	onSelectClient: function (cmp) {
		const me = this,
			vm = me.getViewModel();
		me.openDetailTabForNew(vm.get('selectedClient').getId());
		me.onCancelDialog(cmp);
	},

	onCreateNewClient: function (cmp) {
		const me = this,
			v = me.getView();
		me.onCancelDialog(cmp);
		let dlg = v.add({
			xtype: 'psafsSimplifiedCustomerCreationDialog'
		});
		dlg.on('newclient', me.onNewClientCreation, me);
		dlg.show();
	},

	/**
	 *
	 * @param {PSAFS.customer.CustomerCreationResultOTO} customerCreationResult
	 */
	onNewClientCreation: function (customerCreationResult) {
		const me = this;
		me.openDetailTabForNew(customerCreationResult.customerId);
	},

	openDetailTabForNew: function (customerId = null, profitabilityStudyId = null) {
		PSAFS.view.main.MainTabPanel.openTab({
			xtype: 'psafsFinancialApprovalDetail',
			viewModel: {
				data: {
					customerId: customerId,
					profitabilityStudyId: profitabilityStudyId,
					tabMode: BC.utils.BehaviorUtils.modes.create,
				}
			}
		});
	},

	onApprovalDetail: function () {
		const me = this,
			vm = me.getViewModel();
		PSAFS.view.main.MainTabPanel.openTab({
			xtype: 'psafsFinancialApprovalDetail',
			viewModel: {
				data: {
					financialApprovalId: vm.get('selectedRecord.financialApprovalId'),
					tabMode: BC.utils.BehaviorUtils.modes.view,
				}
			}
		});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onApprovalReportGeneration: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));

		BC.utils.ResourceUtils.generateAndDownloadFile({
			tContext: vm.get('tContext'),
			requestConfig: {
				url: 'finance/readFinancialApprovalReportAsyncProcess.json',
				params: params
			}
		}, true);

	}
});