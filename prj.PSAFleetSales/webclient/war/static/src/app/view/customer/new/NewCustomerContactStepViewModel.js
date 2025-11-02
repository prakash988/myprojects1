/**
 * Wizard: NewCustomer ContactStep ViewModel
 * @author petr.darbujan
 * @since 22.02.2018
 */
Ext.define('PSAFS.view.customer.new.NewCustomerContactStepViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsNewCustomerContactStepViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],


	stores: {},

	data: {
		customerContractId: null,

		subTabMode: BC.utils.BehaviorUtils.modes.create,

		// private ----------------------------------------------------------------------
		/** @type {PSAFS.customer.CustomerContractDataOTO/null} */
		contractData: null,

		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO/null} */
		customerContractDetail: null,

		selectedContract: null

	}
});