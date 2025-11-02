/**
 * Dealer BrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerBrowseTabController', {
	extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsDealerBrowseTabController',

	requires: [
		'PSAFS.modelGen.dealer.DealerBrowseViewOTOModel'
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
			/** @type {PSAFS.dealer.DealerBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.dealer.DealerBrowseViewOTOModel.metadata.dealerListExportPermissionLevel.name,
			d.dealerListExportPermissionLevel
		);
	},

	onBtnDetail: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.dealer.DealerItemOTO} data
			 */
			data = vm.get('selectedRecord').getData(),
			dealerId = Ext.isObject(data) ? data.dealerId : null,
			dealerNumber = Ext.isObject(data) ? data.dealerNumber : null;

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						dealerId: dealerId,
						mandantContext: vm.get('mandantContext'),
						dealerNumber: dealerNumber
					}
				}
			},
			v.getDealerDetailTabConfig())
		);
	}
});