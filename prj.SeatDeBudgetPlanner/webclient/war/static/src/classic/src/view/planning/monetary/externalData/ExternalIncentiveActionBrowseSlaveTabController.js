/**
 * External Incentive Action Browse Slave Tab Controller
 *
 * @author priyanka.khatawate
 * @since 07-05-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpExternalIncentiveActionBrowseSlaveTabController',

	onRefresh: function () {
		this.getViewModel().getStore('externalIncentiveActionBrowseStore').reload();
	},

	onGridStoreResponseData: function (store, result) {
		var vm = this.getViewModel();
		if (result.success && result) {
			vm.set('externalActionDataUpdatingPermissionLevel', result.externalActionDataUpdatingPermissionLevel);
			vm.set('externalIncentiveActionExportListPermissionLevel', result.externalIncentiveActionExportListPermissionLevel);
		}
	}
});