/**
 * Customer Contact frequency report dialog viewModel
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerPerformance.CustomerPerformanceReportViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerPerformanceReportViewModel',

	requires: [
		'BC.store.PrimitiveValueStore',
		'Ext.data.proxy.Memory'
	],

	stores: {
		evaluationYearStore: {
			type: 'bcPrimitiveValueStore',
			proxy: 'memory',
			data: function(){
				var currentYear = new Date().getFullYear();
				var years = [];
				var y = 2012;
				while (y <= currentYear) {
					years.push({id: y, text: y});
					y++;
				}

				return years
			}()
		}
    },

    data: {
		evaluationYearSelection: null
	}
});