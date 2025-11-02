/**
 * Contract BrowseTab Controller
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.contract.ContractBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContractBrowseTabController',

	uses: [
		'PSAFS.modelGen.customer.CustomerContractItemOTOModel',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	onRefresh: function () {
		this.getStore('gridStore').reload();
	},

	onBtnDetail: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			customerContractId = selectedRecord.getId(),
			customerId = selectedRecord.get(PSAFS.modelGen.customer.CustomerContractItemOTOModel.metadata.customerId.name);

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						customerId: customerId,
						customerContractId: customerContractId,
						mandantContext: vm.get('mandantContext'),
						defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name
					}
				}
			},
			view.getCustomerDetailTabConfig())
		)
	}

});