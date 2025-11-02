/**
 * AcceptedPrizeList Widget Controller
 *
 * @author  priyanka.khatawate
 * @since 14-05-2019
 */
Ext.define('SDSC.community.widgets.prize.AcceptedPrizeListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscAcceptedPrizeListWidgetController',

	onRefresh: function () {

		var vm = this.getViewModel(),
			store = this.getStore('acceptedPrizeListStore');

		if (!store) {
			vm.notify();
			store = this.getStore('acceptedPrizeListStore');
		}
		if (store) {
			store.reload();
		}
	},
	onAcceptedPrizeListResponseData: function (store, result) {
		var vm = this.getViewModel();
		/**
		 * @type {	SDSC.prize.AcceptedPrizeBrowseViewOTO} data
		 */
		var data = result.data;
		if (result.success && data) {
			vm.set('acceptedPrizeListExportPermissionLevel', data.acceptedPrizeListExportPermissionLevel);
			vm.set('year', data.selectedYear);
			vm.set('profitTaxationReportGenerationPermissionLevel', data.profitTaxationReportGenerationPermissionLevel);
			vm.set('totalTaxPaidBySeat', data.totalTaxPaidBySeat);
			vm.set('maxTaxPaidBySeat', data.maxTaxPaidBySeat);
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