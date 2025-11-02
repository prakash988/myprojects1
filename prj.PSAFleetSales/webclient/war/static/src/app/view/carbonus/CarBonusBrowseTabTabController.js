/**
 * Customer AddressSubTab Controller
 *
 * @author Adam Dressler
 * @since 02-15-2018
 */
Ext.define('PSAFS.view.carbonus.CarBonusBrowseTabTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarBonusBrowseTabTabController',

	requires: [
		'BC.EnumMetadata',
		'PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var metadata = PSAFS.modelGen.car.CarBonusApplicationBrowseViewOTOModel.metadata,
			/** @type {PSAFS.car.CarBonusApplicationBrowseViewOTO} */
			d = data.data;

		this.getViewModel().set(metadata.carBonusApplicationListExportPermissionLevel.name, d.carBonusApplicationListExportPermissionLevel);
		this.getViewModel().set('pdfColumnHidden', d.carBonusApplicationReportGenerationPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
	},

	onRefresh: function () {
		var store = this.getViewModel().getStore('customerCarBonusStore');

		if (store){
			store.reload();
		}
	},

	onBtnDetail: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			/** @type {PSAFS.car.CarBonusApplicationItemOTO} data */
			data = vm.get('customerCarBonusSelection').getData(),
			customerId = Ext.isObject(data) ? data.customerId : null,
			carBonusApplicationId = Ext.isObject(data) ? data.carBonusApplicationId : null;

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						customerId: customerId,
						mandantContext: vm.get('mandantContext'),
						carBonusApplicationId: carBonusApplicationId,
						defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name,
						isOPV: true
					}
				}
			},
			view.getCustomerDetailTabConfig())
		)
	}

});