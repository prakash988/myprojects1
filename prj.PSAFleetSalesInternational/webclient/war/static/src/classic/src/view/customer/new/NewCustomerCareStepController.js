/**
 * NewCustomer - CareStep - Controller
 *
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerCareStepController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsNewCustomerCareStepController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel'
	],

	uses: [
		'BC.utils.RequestUtils',
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onShow: function () {
		var view = this.getView().down(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerCareDataOTO}
			 */
			customerCareData = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerCare.name],
			zip = vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.zip.name),
			customerCareType = vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCareType.name),
			originalZip = vm.get('originalZip'),
			originalCustomerCareType = vm.get('originalCustomerCareType');

		view.validate();
		vm.set('CustomerCareFormMode', BC.utils.BehaviorUtils.modes.create);

		if (originalCustomerCareType !== customerCareType || (originalZip !== zip && customerCareType === PSAFS.EnumMetadata.customer.CustomerMarketDependentCareType.constants.NATIONAL_KAM.name)) {
			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'customer/readCustomerCareDataForWizard.json',
					params: {
						customerCareType: customerCareType,
						zip: zip
					},
					tContext: vm.get('tContext'),
				})
				.then(function (result) {
						/** @type{PSAFS.customer.CustomerCareDataOTO} data */
						var data = result.data;

						if (result.success && data) {
							vm.set('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerCare.name, data);
							vm.set('customerCareData', data);

							vm.notify(); // recalculate bindings (klassifizierung field will be rendered)
							view.validate(); // field klassifizierung will be correctly validated now
						}
					}
				).always(view.setLoading.bind(view, false))
				.done();
		} else {
			vm.set('customerCareData', customerCareData); // set data to form
			vm.notify(); // recalculate bindings (klassifizierung field will be rendered)
			view.validate(); // field klassifizierung will be correctly validated now
		}
		vm.set('originalZip', zip);
		vm.set('originalCustomerCareType', customerCareType);

	},

	onHide: function () {
		// var vm = this.getViewModel(),
		// 	customerCare = this.getView().down().getController().createCustomerCareITO();
		//
		// vm.set('wizardData.customerCare', customerCare);
	}
});