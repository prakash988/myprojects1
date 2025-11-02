/**
 * Wizard: NewCustomer ProfileStep
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerProfileStep', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsNewCustomerProfileStep',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.view.customer.new.NewCustomerProfileStepController',
		'PSAFS.view.customer.new.NewCustomerProfileStepViewModel',
		'PSAFS.view.customer.profile.CustomerProfileBody'
	],

	viewModel: { type: 'psafsNewCustomerProfileStepViewModel' },
	controller: /*  */ 'psafsNewCustomerProfileStepController',

	title: PSAFS.i18n.text.customer.wizard.title.CUSTOMERPROFILE,

	listeners: {
		show: 'onRefresh'
	},

	modeHolder: true,
	mode: BC.utils.BehaviorUtils.modes.edit,

	items: [
		{
			xtype: 'psafsCustomerProfileBody',
			reference: 'customerProfileBody'
		}
	],

	isValid: function(){
		return this.lookupReference('customerProfileBody').isValid();
	}
});