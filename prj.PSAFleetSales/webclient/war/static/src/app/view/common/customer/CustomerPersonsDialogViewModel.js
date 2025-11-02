/**
 * CustomerPersonsDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.common.customer.CustomerPersonsDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerPersonsDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		customerPersonComboStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerPersons.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

    data: {
		selectedCustomerPerson: null
	}
});