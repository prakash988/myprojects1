/**
 *
 * @author adam.dressler
 * @since 13.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesRegistrationStatistics.SalesRegistrationStatisticsController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSalesRegistrationStatisticsController',

	requires: [
		'BC.utils.RequestUtils'
	],

	onShow: function () {
		var vm = this.getViewModel(),
			registrationStatisticsStore = vm.getStore('registrationStatisticsStore'),
			saleRegistrationId = vm.get('saleRegistrationId'),
			competitionId = vm.get('competitionId');

		if (saleRegistrationId && !competitionId) {
			BC.utils.RequestUtils
				.ajax({
					url: 'salesRegistration/readSaleRegistrationStatistics.json',
					tContext: vm.get('tContext'),
					params: {
						saleRegistrationId: saleRegistrationId
					}
				})
				.then(function (result) {
					/**
					 * @type {SDSC.sales.SaleRegistrationStatisticsOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('showReasons', data.itemList.length !== 0);
						vm.set('saleRegistrationForceValidationDataViewingPermissionLevel', data.saleRegistrationForceValidationDataViewingPermissionLevel);
						registrationStatisticsStore.setData(data.itemList);
					}
				})
				.done();
		}

		if (saleRegistrationId && competitionId) {
			BC.utils.RequestUtils
				.ajax({
					url: 'sales/readSaleRegistrationStatistics.json',
					tContext: vm.get('tContext'),
					params: {
						saleRegistrationId: saleRegistrationId,
						competitionId: competitionId
					}
				})
				.then(function (result) {
					/**
					 * @type {SDSC.sales.SaleRegistrationStatisticsOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						registrationStatisticsStore.setData(data.itemList);
					}
				})
				.done();
		}
	}

});