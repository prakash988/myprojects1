/**
 * Wizard: NewCustomer - Address step controller
 *
 * @author petr.darbujan
 * @since 16.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerAddressStepController', {
    extend: 'BC.view.panel.SlaveTabController',
    alias: 'controller.psafsNewCustomerAddressStepController',

	requires: [
		'PSAFS.EnumMetadata'
	],

	uses: [
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			subTabBodyVm = this.getView().down('psafsCustomerAddressBody').getViewModel(),
			customerAddressData = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name];

		if (customerAddressData){
			vm.set('customerAddressData', customerAddressData);
			subTabBodyVm.getStore('customerTypeStore').setData(customerAddressData.availableCustomerTypes);
			subTabBodyVm.getStore('emailSupportTypeStore').setData(customerAddressData.availableEmailSupportTypeList);
			subTabBodyVm.set('selectedCustomerOrigin', customerAddressData.customerOrigin);
		}

		if (vm.get('workflowData.externalData.workflowType') === PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.UNKNOWN_OPV_CUSTOMER_IDENT.name){
			customerAddressData.customerName = vm.get('workflowData.externalData.opvCustomerName');
			customerAddressData.street = vm.get('workflowData.externalData.opvStreet');
			customerAddressData.streetNumber = vm.get('workflowData.externalData.opvStreetNumber');
			customerAddressData.zip = vm.get('workflowData.externalData.opvZip');
			customerAddressData.city = vm.get('workflowData.externalData.opvCity');

			vm.set('workflowData.externalData.workflowType', null);
		}

    	vm.set('customerAddressData', customerAddressData);

		this.getView().down('psafsCustomerAddressBody').validate();
		this.getView().down('psafsCustomerAddressBody').isValid();
		subTabBodyVm.notify();
	},

	onHide: function () {
		this.getViewModel().set('wizardData.customerAddress',this.getViewModel().get('customerAddressData'));
	}
});