/**
 * External Bank Action Browse SlaveTab Controller
 *
 * @author priyanka.khatawate
 * @since 23-04-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpExternalBankActionBrowseSlaveTabController',

	onRefresh: function () {
		this.getViewModel().getStore('externalBankActionBrowseStore').reload();
	},

	onGridStoreResponseData: function (store, result) {
		var vm = this.getViewModel();
		var data = result;
		if (result.success && data) {
			vm.set('externalActionDataUpdatingPermissionLevel', result.externalActionDataUpdatingPermissionLevel);
			vm.set('externalBankActionExportListPermissionLevel', data.externalBankActionExportListPermissionLevel);
		}
	}
});