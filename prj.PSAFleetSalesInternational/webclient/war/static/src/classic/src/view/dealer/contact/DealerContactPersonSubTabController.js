/**
 * DealerContactPersonSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsDealerContactPersonSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel();

		if (vm.getStore('dealerContactPersonBrowseStore')) {
			vm.getStore('dealerContactPersonBrowseStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.dealer.DealerPersonBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel.metadata.dealerPersonsModificationPermissionLevel.name,
			d.dealerPersonsModificationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel.metadata.dealerPersonListExportPermissionLevel.name,
			d.dealerPersonListExportPermissionLevel
		);
	},

	onContactPersonDetailEdit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getContactPersonDialog(),
			/**
			 * @type {PSAFS.dealer.DealerPersonItemOTO}
			 */
			selection = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').data : vm.get('selectedRecord');

		if (Ext.isObject(selection)) {
			dlg.getController().loadDetail(selection.dealerPersonId, BC.utils.BehaviorUtils.modes.edit);
		}
	},

	onOpenDetail: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getContactPersonDialog(),
			/**
			 * @type {PSAFS.dealer.DealerPersonItemOTO}
			 */
			selection = vm.get('selectedRecord').data;

		if (selection) {
			dlg.getController().loadDetail(selection.dealerPersonId, BC.utils.BehaviorUtils.modes.view);
		}
	}
});