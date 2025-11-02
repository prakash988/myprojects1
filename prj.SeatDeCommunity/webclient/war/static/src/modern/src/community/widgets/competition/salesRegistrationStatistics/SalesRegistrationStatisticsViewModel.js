/**
 *
 * @author adam.dressler
 * @since 13.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesRegistrationStatistics.SalesRegistrationStatisticsViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSalesRegistrationStatisticsViewModel',

	requires: [
		'BC.data.Store'
	],

	stores: {
		registrationStatisticsStore: {
			type: 'bcStore'
		}
	},

	data: {
		showReasons: null,
		competitionId: null,
		saleRegistrationId: null,
		saleRegistrationForceValidationDataViewingPermissionLevel: null
	}

});