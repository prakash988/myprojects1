/**
 * Wizard: NewCustomer - Address step viewModel
 *
 * @author petr.darbujan
 * @since 16.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerAddressStepViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsNewCustomerAddressStepViewModel',

    stores: {},

    data: {
		customerAddressData: null
    }
});