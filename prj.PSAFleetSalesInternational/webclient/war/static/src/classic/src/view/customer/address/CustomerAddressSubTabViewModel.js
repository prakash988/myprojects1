/**
 * CustomerAddressSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 04-10-2017
 */
Ext.define('PSAFS.view.customer.address.CustomerAddressSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerAddressSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel'
	],

	stores: {},

	formulas: {
		editBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'customerAddressData.' + PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddressDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

	data: {
		customerAddressData: null,
		customerAddressFieldDescriptorList: null,
		addressSlaveTabMode: BC.utils.BehaviorUtils.modes.view
	}
});