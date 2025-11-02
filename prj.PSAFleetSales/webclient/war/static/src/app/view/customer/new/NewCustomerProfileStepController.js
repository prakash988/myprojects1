/**
 * Wizard: NewCustomer ProfileStep Controller
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerProfileStepController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsNewCustomerProfileStepController',

	requires: [
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			customerProfile = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerProfile.name],
			view = this.getView().down('psafsCustomerProfileBody');

		view.lookupController().setCustomerProfileData(customerProfile);

		if (vm.get('wizardData.mainCustomerPerson.unknownConsentToPersonDataProcessing') && this.getView().up('psafsNewCustomerWizard').showConsentUknownWarning){
			this.getView().up('psafsNewCustomerWizard').showConsentUknownWarning = false;
			BC.utils.MessageUtils.showInfo(PSAFS.i18n.text.customer.person.CONSENTUNKNOWNWARNING, vm.get('mandantContext'));
		}
		view.validate();
	}
});