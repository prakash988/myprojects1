/**
 * Car Model Browse Grid Controller
 *
 * @author ilja.meleskevic
 * @since 7/12/2023
 */
Ext.define('SDBP.view.carModel.browse.CarModelBrowseGridController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarModelBrowseGridController',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.admin.car.CarModelBrowseViewOTOModel',
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object}   data
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel();

		/** @type {SDBP.admin.car.CarModelBrowseViewOTO} */
		const d = data.data;

		vm.set(
			SDBP.modelGen.admin.car.CarModelBrowseViewOTOModel.metadata.carModelListExportPermissionLevel.name,
			d.carModelListExportPermissionLevel
		);
		vm.set(
			SDBP.modelGen.admin.car.CarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name,
			d.carModelCreationPermissionLevel
		);
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			id = vm.get('selectedRecord.carModelId');

		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openCarModelDetail(id);
		}
	},

	onBtnNew: function () {
		SDBP.MainTabPanel.openCarModelDetail(null, BC.utils.BehaviorUtils.modes.create);
	}
});