/**
 * NewCustomer wizard - CareStep - ViewModel
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerCareStepViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsNewCustomerCareStepViewModel',

	stores: {},

	data: {
		originalZip: null,
		originalCustomerCareType: null,
	}
});