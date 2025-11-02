/**
 *
 * @author adam.dressler
 * @since 03.04.2019
 */
Ext.define('PSAFS.view.advertisingSubsidy.ApplicationAdvertisingSubsidyBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsApplicationAdvertisingSubsidyBrowseTabController',

	requires: [
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('applicationAdvertisingSubsidyStore');

		if (store) {
			store.reload();
		}
	},

	onItemDblClick: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			data = vm.get('applicationAdvertisingSubsidySelection').getData(),
			customerId = Ext.isObject(data) ? data.customerId : null,
			applicationAdvertisingSubsidyId = Ext.isObject(data) ? data.carBonusApplicationId : null;

		PSAFS.MainTabPanel.openTab(
			Ext.apply({
				viewModel: {
					data: {
						customerId: customerId,
						mandantContext: vm.get('mandantContext'),
						applicationAdvertisingSubsidyId: applicationAdvertisingSubsidyId,
						defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel.name
					}
				}
			},
			view.getCustomerDetailTabConfig()
			)
		)
	}
});