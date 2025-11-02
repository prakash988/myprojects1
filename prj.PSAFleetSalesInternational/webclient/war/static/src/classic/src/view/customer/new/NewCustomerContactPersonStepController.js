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
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} customerContactPersonData
			 */
			customerContactPersonData = vm.get('wizardData')[PSAFS.modelGen.customer.CustomerWizardOTOModel.metadata.mainCustomerPerson.name];

		this.getView().down('psafsDealerContactPersonDetailForm').validate();
		vm.notify();

		vm.set('dialogRecord', customerContactPersonData);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);

		this.getView().down('psafsDealerContactPersonDetailForm').on('render', function () {
			console.log('hello')
		})
	},

	onHide: function () {
		this.getViewModel().set('wizardData.mainCustomerPerson', this.getViewModel().get('dialogRecord'));
	}
});