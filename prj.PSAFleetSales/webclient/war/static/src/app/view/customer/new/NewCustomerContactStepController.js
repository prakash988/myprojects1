/**
 * Wizard: NewCustomer ContactStep Controller
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerContactStepController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsNewCustomerContactStepController',

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			view = this.getView().down('psafsCustomerContractBody');

		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
		var customerContract = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerContract.name];

		/** @type {PSAFS.customer.CustomerCareDataOTO} */
		var customerCare = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerCare.name];

		vm.set('subTabMode', vm.get('newCustomerWizardMode'));  // the 'subTabMode' has to be set: It is used in the "body" when it is used as customerDetail's subTab

		//var dealerChanged = (vm.get('wizardSelectedDealerId') !==  BC.utils.RecordUtils.idOf(customerContract.dealerId));

		var dealerChanged = false;

		if (customerCare) {
			dealerChanged = (!Ext.isEmpty(customerContract.dealerId) && customerContract.dealerId !== BC.utils.RecordUtils.idOf(customerCare.dealer));

			customerContract.dealerId = BC.utils.RecordUtils.idOf(customerCare.dealer);
			customerContract.customerKamSalesAreaId = BC.utils.RecordUtils.idOf(customerCare.kamSalesArea);
			customerContract.customerCareType = customerCare.customerCareType;
			customerContract['dealerChanged'] = dealerChanged;
		}

		vm.set('customerContractDetail', customerContract);
		this.lookupReference('customerContractBody').fireEvent('refresh');
	}
});