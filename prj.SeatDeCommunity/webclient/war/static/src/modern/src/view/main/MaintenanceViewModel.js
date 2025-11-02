/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 11.06.2019
 */
Ext.define('SDSC.view.main.MaintenanceViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMaintenanceViewModel',

	stores: {},

	data: {
		maintenanceInfo: null,
		duration: null,
		endDate: null
	}
});