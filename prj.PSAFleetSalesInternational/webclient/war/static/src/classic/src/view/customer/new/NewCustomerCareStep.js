/**
 * wizard: NewCustomer - CareStep
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerCareStep', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsNewCustomerCareStep',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.view.customer.care.utils.CustomerCareForm',
		'PSAFS.view.customer.new.NewCustomerCareStepController',
		'PSAFS.view.customer.new.NewCustomerCareStepViewModel'
	],

	viewModel: { type: 'psafsNewCustomerCareStepViewModel' },
	controller: /*  */ 'psafsNewCustomerCareStepController',

	title: PSAFS.i18n.text.customer.wizard.title.CUSTOMERCARE,

	listeners: {
		render: 'onRefresh',
		show: 'onShow',
		hide: 'onHide'
	},

	items: [
		{
			xtype: 'psafsCustomerCareForm',
			reference: 'customerCareBody',
			bindToRecord: 'customerCareData',
			bind: {
				customerCareData: '{customerCareData}'
			},
			modeHolder: true,
			mode: BC.utils.BehaviorUtils.modes.create
		}
	],

	beforeNext: function () {
		const body = this.lookupReference(`customerCareBody`);
		return body.doAdditionalValidation();
	},

	isValid: function () {
		const body = this.lookupReference(`customerCareBody`);
		return body.isValid();
	}
});