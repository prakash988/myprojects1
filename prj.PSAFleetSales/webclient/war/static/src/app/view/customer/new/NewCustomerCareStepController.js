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
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	uses: [
		'PSAFS.modelGen.customer.CustomerWizardOTOModel'
	],

	onShow: function () {
		var view = this.getView().down(),
			vm = this.getViewModel(),
			customerCareData = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerCare.name],
			zip = vm.get('wizardData.' + PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerAddress.name + '.zip');

		if (vm.get('wizardData.responsibleDealerPerson')){
			customerCareData.responsibleDealerPerson = vm.get('wizardData.responsibleDealerPerson');
		}

		view.validate();
		if (zip) {
			BC.utils.RequestUtils
				.ajax({
					url: 'system/readKamSalesAreaZip.json',
					params: {
						includeSalesAreaResponsibleKamUsers: true,
						zipCode: vm.get('workflowData.externalData.opvZip') || zip,
						mandantContext: vm.get('mandantContext')
					},
					tContext: vm.get('tContext'),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					/** @type{PSAFS.system.SalesAreaOTO} data */
					var data = result.data;

					if (result.success && data) {
						vm.set('CustomerCareFormMode', BC.utils.BehaviorUtils.modes.create);
						vm.set(PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.mainDealerModificationPermissionLevel.name,
							vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.customerCare.name]
								[PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.mainDealerModificationPermissionLevel.name]);

						vm.set('preferredKamSalesAreaModificationPermissionLevel', vm.get('wizardData.customerCare.preferredKamSalesAreaModificationPermissionLevel'));
						vm.set('customerCareTypeModificationPermissionLevel', vm.get('wizardData.customerCare.customerCareTypeModificationPermissionLevel'));

						customerCareData.customerCareTypeModificationPermissionLevel = vm.get('wizardData.customerCare.customerCareTypeModificationPermissionLevel');
						customerCareData.preferredKamSalesAreaModificationPermissionLevel = vm.get('wizardData.customerCare.preferredKamSalesAreaModificationPermissionLevel');
						customerCareData.kamSalesArea = data;

						if (vm.get('workflowData.externalData.workflowType')&& vm.get('workflowData.externalData.workflowType') !== PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.UNKNOWN_OPV_CUSTOMER_IDENT.name) {
							customerCareData.responsibleDealerPerson = {
								id: data.id,
								text: data.responsibleKamUserName
							};
						}

						if (data.responsibleKamUserName){
							customerCareData.responsibleSalesAreaKamUserName = data.responsibleKamUserName;
						}

						vm.set('customerCareData', customerCareData); // set data to form
						vm.notify(); // recalculate bindings (klassifizierung field will be rendered)
						view.validate(); // field klassifizierung will be correctly validated now
					}
				})
				.done();
		}
	},

	onHide: function () {
		// var vm = this.getViewModel(),
		// 	customerCare = this.getView().down().getController().createCustomerCareITO();
		//
		// vm.set('wizardData.customerCare', customerCare);
	}
});