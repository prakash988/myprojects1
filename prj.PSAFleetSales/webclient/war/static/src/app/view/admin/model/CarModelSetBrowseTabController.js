/**
 * CarModelSetBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarModelSetBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel'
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
			/** @type {PSAFS.admin.CarModelSetBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel.metadata.carModelSetConditionTemplateGenerationPermissionLevel.name, d.carModelSetConditionTemplateGenerationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel.metadata.carModelSetCreationPermissionLevel.name, d.carModelSetCreationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel.metadata.carModelSetListExportPermissionLevel.name, d.carModelSetListExportPermissionLevel);
	},

	onCreateModelSet: function () {
		this.onOpenCarModelSetDetailTab(BC.utils.BehaviorUtils.modes.create, null);
	},

	onBtnDetail: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.admin.CarModelSetItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			carModelSetId = Ext.isObject(data) ? data.carModelSetId : null;

		this.onOpenCarModelSetDetailTab(BC.utils.BehaviorUtils.modes.view, carModelSetId)
	},

	onOpenCarModelSetDetailTab: function (mode, carModelSetId) {
		var v = this.getView(),
			vm = this.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						carModelSetId: carModelSetId,
						tabMode: mode,
						mandantContext: vm.get('mandantContext')
					}
				}
			},
			v.getCarModelSetDetailTabConfig())
		);
	}
});