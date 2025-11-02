/**
 * CustomerProfile SubTab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-11-2017
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerProfileSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerProfileDataOTOModel'
	],

	formulas: {
		editBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileDataModificationPermissionLevel.name
		)
	},

	data: {
		profileSlaveTabMode: BC.utils.BehaviorUtils.modes.view
	}
});