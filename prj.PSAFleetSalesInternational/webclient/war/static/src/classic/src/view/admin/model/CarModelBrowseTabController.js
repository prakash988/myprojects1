/**
 * CarModelBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 28-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCarModelBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelBrowseViewOTOModel'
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
			/** @type {PSAFS.admin.CarModelBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.affectedCarModelVersionCodesReportGenerationPermissionLevel.name, d.affectedCarModelVersionCodesReportGenerationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name, d.carModelCreationPermissionLevel);
		vm.set(PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.carModelListExportPermissionLevel.name, d.carModelListExportPermissionLevel);
	},

	onSelectedValueChange: function (selectedValue, grid) {
		const me = this,
			vm = me.getViewModel(),
			gridStore = vm.getStore('gridStore');

		gridStore.getProxy().setExtraParam('carModelDefinitionType', selectedValue);
		vm.set('carModelDefinitionType', selectedValue);
		grid.setGridConfig(PSAFS.EnumMetadata.grid.CarModelGridViewType.constants.DEFAULT.name);
	},

	/**
	 * @param {PSAFS.admin.CarModelAttributeCellValueOTO} value
	 * @returns {string}
	 */
	carModelAttributeCellValueRenderer: function (value) {
		if (Ext.isObject(value) && value.value) {
			return (value.included)
				? value.value
				: '<del>' + value.value + '</del>';
		}
		return '';
	},

	onCreateCarModel: function () {
		this.onOpenCarModelDetailTab(BC.utils.BehaviorUtils.modes.create, null);
	},

	onBtnDetail: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.admin.CarModelItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			carModelId = Ext.isObject(data) ? data.carModelId : null;

		this.onOpenCarModelDetailTab(BC.utils.BehaviorUtils.modes.view, carModelId);
	},

	onOpenCarModelDetailTab: function (mode, carModelId) {
		var v = this.getView(),
			vm = this.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						carModelId: carModelId,
						tabMode: mode,
						mandantContext: vm.get('mandantContext')
					}
				}
			},
			v.getCarModelDetailTabConfig())
		);
	},

	/**
	 *
	 * @param value
	 * @param metadata
	 * @param record
	 */
	carModelVersionCodeRenderer: function (value, metadata, record) {

		var vm = this.getViewModel(),
			/**
			 * @type{PSAFS.admin.CarModelItemOTO} data
			 */
			data = record.getData();

		if (data.carModelVersionCodeVisible) {
			return value;
		} else {
			return BC.utils.LinkUtils.generateLink(PSAFS.i18n.text.admin.model.grid.column.LIST, function () {

				BC.utils.ResourceUtils.generateAndDownloadFile({
					refreshType: 'wait',
					context: { mandantContext: vm.get('mandantContext') },
					requestConfig: {
						url: 'admin/generateAffectedCarModelVersionCodesReport.json',
						params: {
							carModelId: data.carModelId,
							mandantContext: vm.get('mandantContext')
						}
					}
				}, true);
			});
		}
	}
});
