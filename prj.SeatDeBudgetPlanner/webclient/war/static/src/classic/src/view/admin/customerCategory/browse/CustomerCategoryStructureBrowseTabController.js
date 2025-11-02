/**
 * Customer category browseTab Controller
 *
 * @author ilja.meleskevic
 * @since 15/08/2023
 */
Ext.define('SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpCustomerCategoryStructureBrowseTabController',

	requires: [
		'BC.utils.RecordUtils',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object}   data
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel();

		/** @type {SDBP.admin.customer.CustomerCategoryStructureBrowseViewOTO} */
		const d = data.data;

		vm.set(
			SDBP.modelGen.admin.customer.CustomerCategoryStructureBrowseViewOTOModel.metadata.customerCategoryStructureExportPermissionLevel.name,
			d.customerCategoryStructureExportPermissionLevel
		);
	},

	onBtnDetail: function () {

		const vm = this.getViewModel(),
			id = BC.utils.RecordUtils.idOf(vm.get('selectedRecord'));
		if (!Ext.isEmpty(id)) {
			SDBP.MainTabPanel.openCustomerCategoryStructureDetail(id);
		}
	}
});