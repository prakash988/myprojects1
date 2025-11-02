/**
 * Car Model Set Browse Grid Controller
 *
 * @author ilja.meleskevic
 * @since 7/25/2023
 */
Ext.define('SDBP.view.carModelSet.browse.CarModelSetBrowseGridController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCarModelSetBrowseGridController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'SDBP.modelGen.admin.car.CarModelSetBrowseViewOTOModel'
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

		/** @type {SDBP.admin.car.CarModelSetBrowseViewOTO} */
		const d = data.data;

		vm.set(
			SDBP.modelGen.admin.car.CarModelSetBrowseViewOTOModel.metadata.carModelSetListExportPermissionLevel.name,
			d.carModelSetListExportPermissionLevel
		);
		vm.set(
			SDBP.modelGen.admin.car.CarModelSetBrowseViewOTOModel.metadata.carModelSetCreationPermissionLevel.name,
			d.carModelSetCreationPermissionLevel
		);
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			id = vm.get('selectedRecord.carModelSetId');
		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openCarModelSetDetail(id);
		}
	},

	onBtnNew: function () {
		SDBP.MainTabPanel.openCarModelSetDetail(null, BC.utils.BehaviorUtils.modes.create);
	}
});