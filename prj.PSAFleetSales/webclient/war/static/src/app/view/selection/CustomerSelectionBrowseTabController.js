/**
 * CustomerSelectionBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerSelectionBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel'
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
			/** @type {PSAFS.customer.selection.CustomerSelectionBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel.metadata.customerSelectionCreationPermissionLevel.name,
			d.customerSelectionCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel.metadata.customerSelectionListExportPermissionLevel.name,
			d.customerSelectionListExportPermissionLevel
		);
	},

	onBtnNew: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCreateCustomerSelectionDialog();

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		dlg.show();
	},

	onBtnDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerSelectionItemOTO} data
			 */
			data = vm.get('selectedRecord').getData(),
			customerSelectionName = Ext.isObject(data) ? data.customerSelectionName : null,
			customerSelectionId = Ext.isObject(data) ? data.customerSelectionId : null;

		me.doOpenSelectionDetailTab(customerSelectionId, customerSelectionName);
	},

	doOpenSelectionDetailTab: function (customerSelectionId, customerSelectionName) {
		var v = this.getView(),
			vm = this.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						customerSelectionId: customerSelectionId,
						customerSelectionName: customerSelectionName,
						mandantContext: vm.get('mandantContext')
					}
				}
			},
			v.getSelectionDetailTabConfig())
		)
	}
});