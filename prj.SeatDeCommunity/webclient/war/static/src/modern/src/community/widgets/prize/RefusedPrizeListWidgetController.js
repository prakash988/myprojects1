/**
 * RefusedPrizeList Widget Controller
 *
 * @author User
 * @since 10-05-2019
 */
Ext.define('SDSC.community.widgets.prize.RefusedPrizeListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscRefusedPrizeListWidgetController',
	onRefresh: function () {

		var vm = this.getViewModel(),
			store = this.getStore('refusedPrizeListStore');

		if (!store) {
			vm.notify();
			store = this.getStore('refusedPrizeListStore');
		}
		if (store) {
			store.reload();
		}
	},
	onRefusedPrizeListResponseData: function (store, result) {
		var vm = this.getViewModel();

		/**
		 * @type {	SDSC.prize.RefusedPrizeBrowseViewOTO} data
		 */
		var data = result.data;
		if (result.success && data) {
			vm.set('refusedPrizeListExportPermissionLevel', data.refusedPrizeListExportPermissionLevel);
			vm.set('year', data.selectedYear);
		}
	},
	onExecuteFilter: function (cmp, newValue) {
		var vm = this.getViewModel();
		if (vm && newValue) {
			vm.set('year', newValue);
			vm.notify();
			this.onRefresh();
		}
	}

});