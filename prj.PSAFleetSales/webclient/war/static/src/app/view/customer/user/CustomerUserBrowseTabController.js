/**
 * CustomerUserBrowseTabController
 *
 * @author Sreeraj Rajappan
 * @since 20-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerUserBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerUserBrowseViewOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.customer.CustomerUserBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.customer.CustomerUserBrowseViewOTOModel.metadata.customerUserCreationPermissionLevel.name,
			d.customerUserCreationPermissionLevel
		);
	},

	onCreateCustomerUser: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = this.getView().getUserDialog(),
			customerId = vm.get('customerId');

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		dlg.getController().onLoadUserDialogData(customerId, null, BC.utils.BehaviorUtils.modes.create);
	},

	onBtnDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = this.getView().getUserDialog(),
			customerUserId = vm.get('customerUserId');

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		dlg.getController().onLoadUserDialogData(null, customerUserId, BC.utils.BehaviorUtils.modes.view);
	}
});