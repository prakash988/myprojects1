/**
 * Wizard: NewCustomer - ContactPersonStep Controller
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerContactPersonStepController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsNewCustomerContactPersonStepController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onShow: function () {
		var vm = this.getViewModel(),
			subTabBodyVm = this.getView().down('psafsCustomerPersonOtherPersonalDataSubTab') && this.getView().down('psafsCustomerPersonOtherPersonalDataSubTab').getViewModel(),
			customerContactPersonData = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.mainCustomerPerson.name];

		if (vm.get('workflowData.externalData.workflowType') === PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.UNKNOWN_OPV_CUSTOMER_IDENT.name || true) {
			customerContactPersonData.consentToPersonalDataProcessing = {
				isEmailNotAllowed: true,
				isMobileNotAllowed: true,
				isPhoneNotAllowed: true,
				isPostNotAllowed: true,
				isUndeliverableAddress: false,
				isMarketResearchNotAllowed: false,
				isIncorrectAddress: false,
				isCustomerPersonDeceased: false
			};

			customerContactPersonData.street = vm.get('wizardData.customerAddress.street')
				|| vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.street');

			customerContactPersonData.streetNumber = vm.get('wizardData.customerAddress.streetNumber')
				|| vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.streetNumber');

			customerContactPersonData.zip = vm.get('wizardData.customerAddress.zip')
				|| vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.zip');

			customerContactPersonData.city = vm.get('wizardData.customerAddress.city')
				|| vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.city');

			customerContactPersonData.responsibleSalesAreaKamUser = vm.get('wizardData.customerCare.responsibleSalesAreaKamUserName');
			vm.set('isMainModificationPermissionLevel', 'DISABLED');
			vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);

			var customerPersonDetailOTO = PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata;
			vm.set(customerPersonDetailOTO.customerPersonDeletionPermissionLevel.name, customerContactPersonData.customerPersonDeletionPermissionLevel);
			vm.set(customerPersonDetailOTO.customerPersonModificationPermissionLevel.name, customerContactPersonData.customerPersonModificationPermissionLevel);
			vm.set(customerPersonDetailOTO.isActiveModificationPermissionLevel.name, customerContactPersonData.isActiveModificationPermissionLevel);
			vm.set(customerPersonDetailOTO.isMainModificationPermissionLevel.name, customerContactPersonData.isMainModificationPermissionLevel);

			if (vm.get('wizardData.availableEmailSupportTypeList')){
				subTabBodyVm && subTabBodyVm.getStore('emailSupportTypeStore').setData(vm.get('wizardData.availableEmailSupportTypeList'));
			}
		}

		this.getView().down('psafsDealerContactPersonDetailForm').validate();
		vm.notify();

		vm.set('dialogRecord', customerContactPersonData);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);

		this.getView().down('psafsDealerContactPersonDetailForm').on('render', function(){console.log('hello')})
	},

	onHide: function () {
		this.getView().up('psafsNewCustomerWizard').showConsentUknownWarning = true;
		this.getViewModel().set('wizardData.mainCustomerPerson',this.getViewModel().get('dialogRecord'));
	}
});