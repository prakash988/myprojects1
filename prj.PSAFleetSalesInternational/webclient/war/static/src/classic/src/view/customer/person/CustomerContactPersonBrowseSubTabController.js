/**
 * CustomerContactPersonBrowseSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.person.CustomerContactPersonBrowseSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerContactPersonBrowseSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel'
	],

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		const me = this,
			vm = this.getViewModel(),
			store = this.getViewModel().getStore('contactPartnerListGridStore');

		if (store) {
			store.reload();
		}

		if (vm.get('contactPersonDlgOnShow')) {
			me.loadDetail(vm.get('customerPersonId'), BC.utils.BehaviorUtils.modes.view);
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.customer.CustomerPersonBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonCreationPermissionLevel.name,
			d.customerPersonCreationPermissionLevel
		);

		vm.set(
			PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonListExportPermissionLevel.name,
			d.customerPersonListExportPermissionLevel
		);

		vm.set(
			PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonsModificationPermissionLevel.name,
			d.customerPersonsModificationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonsViewingPermissionLevel.name,
			d.customerPersonsViewingPermissionLevel
		);
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerPersonInfoOTO} selection
			 */
			selection = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').data : vm.get('selectedRecord');

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);

		if (selection) {
			me.loadDetail(selection.customerPersonId, BC.utils.BehaviorUtils.modes.edit);
		}
	},

	onCreateContactPerson: function () {
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	onBtnDetail: function () {
		const me = this,
			vm = me.getViewModel(),

			/**
			 * @type {PSAFS.customer.CustomerPersonInfoOTO} selection
			 */
			selection = vm.get('selectedRecord').data;

		if (!BC.utils.BehaviorUtils.isEnabled(vm.get(PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonsViewingPermissionLevel.name))){
			return;
		}

		if (selection) {
			me.loadDetail(selection.customerPersonId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	loadDetail: function (customerPersonId, mode) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getCustomerContactPersonDialog();

		dlg.parentView = v;
		vm.set('dialogMode', mode);
		vm.set('customerInterestId', customerPersonId);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('dialogData', null);
			vm.notify();
		}

		dlg.getController().onLoadDialog(customerPersonId, mode);
	}
});