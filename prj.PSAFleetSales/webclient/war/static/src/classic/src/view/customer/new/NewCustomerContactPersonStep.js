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
		'BC.i18n',
		'BC.utils.MessageUtils',
		'PSAFS.EnumMetadata',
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
			reference: 'newCustomerContactPerson'
		}
	],

	beforeNext: function(){
		var	vm = this.getViewModel(),
			nextTab = false;

		if (!this.getViewModel().get('dialogRecord.businessPhone') && !this.getViewModel().get('dialogRecord.privatePhone') && !this.getViewModel().get('dialogRecord.mobile')) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.customer.contact.person.msg.PHONEVALIDATION, this.getViewModel().get('mandantContext'));
			nextTab = false;
			return nextTab
		}

		if (this.getViewModel().get('dialogRecord.consentToPersonalDataProcessingType.id') === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.UNKNOWN.name) {
			vm.set('wizardData.mainCustomerPerson.unknownConsentToPersonDataProcessing',true);
			nextTab = true;
		}

		if (this.getViewModel().get('dialogRecord.consentToPersonalDataProcessingType.id') === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.GIVEN.name) {
			vm.set('wizardData.mainCustomerPerson.unknownConsentToPersonDataProcessing',false);
			nextTab = true;
		}

		if (this.getViewModel().get('dialogRecord.consentToPersonalDataProcessingType.id') === PSAFS.EnumMetadata.customer.ConsentToPersonalDataProcessingType.constants.WITHDRAWN.name) {
			vm.set('wizardData.mainCustomerPerson.unknownConsentToPersonDataProcessing',false);
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.person.msg.INVALIDATECUSTOMERPERSON, function () {
				nextTab = false;
			})
		}

		return nextTab;
	},

	isValid: function () {
		return this.lookupReference('newCustomerContactPerson').isValid();
	}
});