/**
 * Wizard: NewCustomer - ContactPersonStep
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerContactPersonStep', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsNewCustomerContactPersonStep',

	requires: [
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.view.common.partner.DealerContactPersonDetailForm',
		'PSAFS.view.customer.new.NewCustomerContactPersonStepController',
		'PSAFS.view.customer.new.NewCustomerContactPersonStepViewModel'
	],

	viewModel: { type: 'psafsNewCustomerContactPersonStepViewModel' },
	controller: /*  */ 'psafsNewCustomerContactPersonStepController',

	title: PSAFS.i18n.text.customer.wizard.title.CUSTOMERPERSON,

	listeners: {
		show: 'onShow',
		hide: 'onHide'
	},

	modeHolder: true,
	bind: {
		mode: '{dialogMode}'
	},

	items: [
		{
			xtype: 'psafsDealerContactPersonDetailForm',
			bindToRecord: 'dialogRecord',
			reference: 'newCustomerContactPerson',
			bind: {
				fieldDescriptorList: '{contactPersonFieldDescriptorList}'
			}
		}
	],

	isValid: function () {
		return this.lookupReference('newCustomerContactPerson').isValid();
	}
});