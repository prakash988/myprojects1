/**
 * CustomerARCADSubTabController
 *
 * @author bretislav.kindl
 * @since 29.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.CustomerRrdiNumberSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerRrdiNumberSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerRrdiNumberRelationBrowseViewOTOModel'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onBtnDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			dialog = this.getView().getCustomerRrdiNumberRelationDetailDialog();

		if (selectedRecord) {
			dialog.lookupViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			dialog.lookupViewModel().set('customerRrdiNumberId', selectedRecord.getId());
			dialog.lookupController().onRefresh();
			dialog.show();
		}
	},

	onNewArcad: function () {
		const dialog = this.getView().getCustomerRrdiNumberRelationDetailDialog();
		dialog.lookupViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		//dialog.lookupController().onRefresh();
		dialog.show();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.customer.CustomerRrdiNumberRelationBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.customer.CustomerRrdiNumberRelationBrowseViewOTOModel.metadata.customerRrdiNumberRelationCreationPermissionLevel.name, d.customerRrdiNumberRelationCreationPermissionLevel);
	},

	onBrandColumnRender: function (value, opts, record) {
		const data = record.data;
		if (data.rrdiNumberShared === true) {
			return '<span style="font-style: italic;">' + value.text + '</span>'
		} else {
			return value.text;
		}
	}
});