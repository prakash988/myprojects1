/**
 * SimplifiedCustomerCreationDialogViewModel
 *
 * @author bretislav.kindl
 * @since 17.05.2022
 */
Ext.define('PSAFS.view.customer.new.SimplifiedCustomerCreationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSimplifiedCustomerCreationDialogViewModel',

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		customerCountryStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCountryList.json',
			remoteFilter: false
		},

		preferredKamDistrictStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableKamDistrictAssigmentList.json'
		},
	},

	data: {
		selectedCustomerCountry: null,
		newClientData: null
	}
});