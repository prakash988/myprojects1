/**
 * Customer Contact frequency report dialog controller
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerPerformance.CustomerPerformanceReportController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPerformanceReportController',

	requires: [
		'BC.utils.ResourceUtils'
	],

	onCancel: function () {
		this.getView().hide();
	},

	onDlgShow: function(){
		var vm = this.getViewModel(),
			store = vm.getStore('evaluationYearStore'),
			lastYear = store.getAt(vm.getStore('evaluationYearStore').count()-1);

		vm.set('evaluationYearSelection', lastYear);
	},

	onGenerate: function () {
		var me = this,
			year = this.getViewModel().get('evaluationYearSelection.id');

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			refreshType: 'wait',
			context: { mandantContext: me.getViewModel().get('mandantContext') },
			requestConfig: {
				url: 'customer/generateCustomerPerformanceReport.json',
				params: {
					year: year,
					mandantContext: BC.User.mandantContext
				}
			},
			finishCallbackFn: function () {
				me.getView().hide();
			}
		}, true);
	}
});