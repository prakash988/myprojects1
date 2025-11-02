/**
 * @author adam.dressler
 * @since 03.04.2018
 */
Ext.define('PSAFS.view.opv.CustomerFlowSelectionDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerFlowSelectionDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		customerMandantStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomersByMandant.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					query: null,
					userId: BC.User.userId,
					mandant: BC.User.mandant && BC.User.mandant.id,
					mandantContext: BC.User.mandantContext     //PDA PSAFS-1450: here has to be static definition of the "mandantContext",  dialog is not an item of Main
				}
			}
		}
	},

    data: {
		flowCustomer: null,
		showCombo: false,
		customerFlowSelection: null,
		customerFlowRecord: null,
		mandatContext: BC.userContext
    }
});