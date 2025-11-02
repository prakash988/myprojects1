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

		vm.set('customerAddressData', customerAddressData);

		if (customerAddressData) {
			vm.set('customerAddressData', customerAddressData);
			subTabBodyVm.getStore('customerTypeStore').setData(customerAddressData.availableCustomerTypes);
			subTabBodyVm.getStore('customerCareTypeStore').setData(customerAddressData.availableCustomerCareTypeList);
			subTabBodyVm.getStore('customerDvlaStore').setData(customerAddressData.customerDvlaList);
			subTabBodyVm.set('selectedCustomerOrigin', customerAddressData.customerOrigin);
		}

		this.getView().down('psafsCustomerAddressBody').validate();
		this.getView().down('psafsCustomerAddressBody').isValid();
		subTabBodyVm.notify();
	},

	onHide: function () {
		this.getViewModel().set('wizardData.customerAddress', this.getViewModel().get('customerAddressData'));
	}
});