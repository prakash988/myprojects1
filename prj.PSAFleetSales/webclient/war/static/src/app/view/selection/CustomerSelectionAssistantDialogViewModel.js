/**
 * CustomerSelectionAssistantDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 27-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionAssistantDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerSelectionAssistantDialogViewModel',

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		customerSelectionStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerSelections.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

    data: {
		interestData: null,
		selectedCustomer: null,
		selectedInterestType: null
	}
});