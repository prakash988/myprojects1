/**
 * Central Account List BrowseTab Controller
 *
 * @author ilja.meleskevic
 * @since 10/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.browse.CentralAccountListBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCentralAccountListBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountBrowseViewOTOModel',
		'PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');
		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.centralaccount.CentralAccountBrowseViewOTO} */
			d = data.data;
		vm.set(PSAFS.modelGen.admin.centralaccount.CentralAccountBrowseViewOTOModel.metadata.centralAccountCreationPermissionLevel.name, d.centralAccountCreationPermissionLevel);
	},

	/**
	 * @param {Ext.data.Store | Ext.data.LocalStore} store
	 */
	onGridStoreDataChanged: function (store) {
		const vm = this.getViewModel(),
			newCentralAccountId = vm.get('newCentralAccountId');
		if (newCentralAccountId) {
			const grid = this.getView().down('bcBrowseGridPanel');
			const record = store.getById(newCentralAccountId);
			grid.getSelectionModel().select(record);
			vm.set('newCentralAccountId', null);
		}
	},

	onDetailClick: function () {
		const selectedRecord = this.getViewModel().get('selectedRecord');
		if (selectedRecord) {
			this.showDetail(selectedRecord.getId());
		}
	},

	/**
	 *
	 * @param {String} id selected record id
	 * @param {String} mode
	 */
	showDetail: function (id, mode = BC.utils.BehaviorUtils.modes.view) {
		const me = this,
			v = this.getView();

		let dlg = v.add({
			xtype: 'psafsCentralAccountListDialog',
			viewModel: {
				data: {
					centralAccountId: id,
					dialogMode: mode
				}
			}
		});
		dlg.on('datachanged', me.onDataChanged, me);
		dlg.show();
	},

	onAddCentralAccount: function () {
		this.showDetail(null, BC.utils.BehaviorUtils.modes.create);
	},
	/**
	 *
	 * @param {String} newCentralAccountId id of added central account
	 */
	onDataChanged: function (newCentralAccountId) {
		if (newCentralAccountId) {
			this.getViewModel().set('newCentralAccountId', newCentralAccountId);
		}
		this.onRefresh();
	}

});