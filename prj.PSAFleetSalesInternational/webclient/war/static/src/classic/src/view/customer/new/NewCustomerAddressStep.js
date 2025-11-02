/**
 * Wizard: NewCustomer - Address step
 *
 * @author petr.darbujan
 * @since 16.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerAddressStep', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsNewCustomerAddressStep',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.view.customer.address.CustomerAddressBody',
		'PSAFS.view.customer.new.NewCustomerAddressStepController',
		'PSAFS.view.customer.new.NewCustomerAddressStepViewModel'
	],

	viewModel: { type: 'psafsNewCustomerAddressStepViewModel' },
	controller: /*  */ 'psafsNewCustomerAddressStepController',
	modeHolder: true,
	mode: BC.utils.BehaviorUtils.modes.create,

	title: PSAFS.i18n.text.customer.wizard.title.CUSTOMERADDRESSDATA,

	listeners: {
		render: 'onRefresh',
		hide: 'onHide'
	},

	items: [
		{
			xtype: 'psafsCustomerAddressBody',
			reference: 'customerAddressBody',
			cls: 'topPaddingZero',
			googleMaps: false
		}
	],

	isValid: function () {
		return this.lookupReference('customerAddressBody').isValid();
	}
});