/**
 * Wizard: NewCustomer ContactStep
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerContactStep', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsNewCustomerContactStep',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.view.customer.contract.CustomerContractBody',
		'PSAFS.view.customer.new.NewCustomerContactStepController',
		'PSAFS.view.customer.new.NewCustomerContactStepViewModel'
	],


	viewModel: { type: 'psafsNewCustomerContactStepViewModel' },
	controller: /*  */ 'psafsNewCustomerContactStepController',

	title: PSAFS.i18n.text.customer.wizard.title.CUSTOMERCONTRACT,

	listeners: {
		show: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{newCustomerWizardMode}'
	},

	items: [
		{
			xtype: 'psafsCustomerContractBody',
			reference: 'customerContractBody'
		}
	],

	isValid: function () {
		return this.lookupReference('customerContractBody').isValid();
	},

	createITO: function () {
		return (this.getViewModel().get('newCustomerWizardMode') === BC.utils.BehaviorUtils.modes.create)
			? this.lookupReference('customerContractBody').getNewCustomerContractITO()
			: this.lookupReference('customerContractBody').createChangedCustomerContractITO();
	}

});